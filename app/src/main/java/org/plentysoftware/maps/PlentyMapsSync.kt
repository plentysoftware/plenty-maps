package org.plentysoftware.maps

import android.content.Context
import android.os.Handler
import android.os.Looper
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import org.plentysoftware.connect.Connect
import org.plentysoftware.connect.ConnectClient
import org.plentysoftware.connect.ConnectPull
import org.plentysoftware.connect.ConnectPush
import org.plentysoftware.connect.ConnectRestore
import org.plentysoftware.share.ShareSheet
import org.plentysoftware.share.Sharing
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import org.json.JSONObject
import java.security.MessageDigest
import java.util.UUID
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Saved places with Plenty Connect, like the other Plenty apps.
 *
 * Each of your lists is on your account (backed up to the household server, private to you), shared with the
 * household or just some people (each can edit or only view), or kept on this phone only. Lists shared with you
 * show up here as their own lists, named after whose they are ("Fishing spots · Sarah", "… · Household"). Add,
 * change or delete places in one you can edit and it changes for everyone; changes made to yours by the people
 * you've shared with come back here too.
 */
object PlentyMapsSync {
    const val PLACES = "places"
    private const val EVERY = 15 * 60 * 1000L
    private const val PREFS = "plenty_maps_sync"
    private const val OLD_SHARED = "shared_lists"
    private const val SHARES = "list_shares"
    private const val LOCAL = "local_lists"
    private const val MIRRORS = "mirrors_v07"
    /** Your places and lists that your other phone sends (its records on the server), as they were last in step. */
    private const val OTHERS = "own_others"
    private const val OTHER_LISTS = "own_other_lists"
    /** What [OTHERS] and [OTHER_LISTS] held when this phone left the server, until the first sync after joining again has pulled. */
    private const val FORMER = "own_others_before_leaving"
    private const val FORMER_LISTS = "own_other_lists_before_leaving"
    private const val PULL = "maps_places_v07"
    private const val OLD_SUFFIX = " · Household"
    private val running = AtomicBoolean(false)

    /** This sync's places and lists the server didn't keep: each one's name and the reason, in plain words. */
    private val notKept = java.util.Collections.synchronizedList(ArrayList<Pair<String, String>>())

    /** Refusals that are how sharing works (a view-only list: the server's copy is put back), not problems. */
    private val QUIET = setOf(org.plentysoftware.connect.ConnectProblem.VIEW_ONLY, org.plentysoftware.connect.ConnectProblem.NOT_OWNER)

    /** One change the server didn't keep, unless it's a quiet one ([QUIET]). */
    private fun noteNotKept(name: String?, problem: org.plentysoftware.connect.ConnectProblem?) {
        if (problem == null || problem.code in QUIET) return
        notKept += (name?.trim().orEmpty()) to problem.words
    }

    /**
     * What to show for the places and lists the server didn't keep: the first by name with the server's reason, and
     * how many more there were (null when it kept them all). They stay on this phone and go again next time.
     */
    internal fun summary(context: Context, refused: List<Pair<String, String>>): String? {
        val (name, why) = refused.firstOrNull() ?: return null
        val first = context.getString(if (name.isBlank()) R.string.pm_sync_unnamed else R.string.pm_sync_named, name, why)
        val more = refused.size - 1
        return if (more == 0) first else first + " " + context.resources.getQuantityString(R.plurals.pm_sync_more, more, more)
    }
    private val main = Handler(Looper.getMainLooper())

    private fun prefs(c: Context) = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /**
     * Where each list is kept and who it's shared with: your choices, so they're in their own settings file
     * ([LISTS_FILE], registered in PlentyMaps.setUp) and go with settings files and Move your data. The sync state
     * stays in [PREFS] (this phone's own).
     */
    const val LISTS_FILE = "plenty_maps_lists"
    const val SHARES_KEY = SHARES
    const val LOCAL_KEY = LOCAL

    private fun lists(c: Context): android.content.SharedPreferences {
        val l = c.getSharedPreferences(LISTS_FILE, Context.MODE_PRIVATE)
        if (!l.contains(SHARES)) {
            // before 0.20.0 these were kept with the sync state; 0.6 kept lists shared with the household by name
            val p = prefs(c)
            val shares = p.getString(SHARES, null) ?: JSONObject(p.getStringSet(OLD_SHARED, emptySet())!!.associateWith { "household:view" }).toString()
            l.edit().putString(SHARES, shares).putStringSet(LOCAL, p.getStringSet(LOCAL, emptySet())!!).apply()
            p.edit().remove(SHARES).remove(LOCAL).remove(OLD_SHARED).apply()
        }
        return l
    }

    /** A list-shares value from a settings file: list name -> a way of sharing the server understands. */
    fun validShares(v: String): Boolean = try {
        val o = JSONObject(v)
        o.length() <= 5000 && o.keys().asSequence().all { k ->
            val share = o.optString(k)
            k.length <= 300 && share.length <= 2000 && SHARE_TEXT.matches(share)
        }
    } catch (_: Exception) {
        false
    }

    private val SHARE_TEXT = Regex("^[A-Za-z0-9:;,=_.-]+$")

    private fun shares(c: Context): MutableMap<String, String> {
        val o = try {
            JSONObject(lists(c).getString(SHARES, "{}")!!)
        } catch (_: Exception) {
            JSONObject()
        }
        return o.keys().asSequence().associateWith { o.getString(it) }.toMutableMap()
    }

    fun shareOf(c: Context, list: String): String = shares(c)[list] ?: Sharing.PRIVATE

    fun isLocal(c: Context, list: String) = list in lists(c).getStringSet(LOCAL, emptySet())!!

    fun placeOf(c: Context, list: String): ShareSheet.Place = when {
        isLocal(c, list) -> ShareSheet.Place.DEVICE
        Sharing.isShared(shareOf(c, list)) -> ShareSheet.Place.FAMILY
        else -> ShareSheet.Place.ACCOUNT
    }

    fun set(c: Context, list: String, share: String, place: ShareSheet.Place) {
        val s = shares(c)
        val l = lists(c).getStringSet(LOCAL, emptySet())!!.toMutableSet()
        if (place == ShareSheet.Place.DEVICE) l.add(list) else l.remove(list)
        if (place == ShareSheet.Place.FAMILY && Sharing.isShared(share)) s[list] = share else s.remove(list)
        lists(c).edit().putString(SHARES, JSONObject(s as Map<*, *>).toString()).putStringSet(LOCAL, l).apply()
    }

    /** How many of your lists are shared (for the settings row). */
    fun sharedCount(c: Context) = shares(c).count { Sharing.isShared(it.value) }

    // ------------------------------------------------------------------ lists shared with you

    /**
     * A list shared with you, here: its record, the name it has here, whose it is, whether you can only view it,
     * and its places (record id → what it was when last in step).
     */
    class Mirror(val id: String, val name: String, val owner: String, val share: String, val view: Boolean, val places: MutableMap<String, Place>)

    class Place(val name: String, val lat: Double, val lon: Double, val notes: String, val color: Int, val rev: Long) {
        fun same(o: Place) = name == o.name && notes == o.notes && color == o.color && near(o.lat, o.lon)
        fun near(la: Double, lo: Double) = kotlin.math.abs(lat - la) < 1e-6 && kotlin.math.abs(lon - lo) < 1e-6
    }

    private fun mirrors(c: Context): MutableMap<String, Mirror> {
        val o = try {
            JSONObject(prefs(c).getString(MIRRORS, "{}")!!)
        } catch (_: Exception) {
            JSONObject()
        }
        val out = LinkedHashMap<String, Mirror>()
        for (id in o.keys()) {
            val m = o.getJSONObject(id)
            val ps = m.optJSONObject("places") ?: JSONObject()
            val places = HashMap<String, Place>()
            for (pid in ps.keys()) {
                val p = ps.getJSONObject(pid)
                places[pid] = Place(p.optString("n"), p.optDouble("a"), p.optDouble("o"), p.optString("d"), p.optInt("c"), p.optLong("r"))
            }
            out[id] = Mirror(id, m.optString("name"), m.optString("owner"), m.optString("share"), m.optBoolean("view"), places)
        }
        return out
    }

    private fun saveMirrors(c: Context, all: Map<String, Mirror>) {
        val o = JSONObject()
        all.values.forEach { m ->
            val ps = JSONObject()
            m.places.forEach { (pid, p) -> ps.put(pid, JSONObject().put("n", p.name).put("a", p.lat).put("o", p.lon).put("d", p.notes).put("c", p.color).put("r", p.rev)) }
            o.put(m.id, JSONObject().put("name", m.name).put("owner", m.owner).put("share", m.share).put("view", m.view).put("places", ps))
        }
        prefs(c).edit().putString(MIRRORS, o.toString()).apply()
    }

    /** Lists here that are someone else's (shared with you). */
    fun isMirror(c: Context, name: String) = mirrors(c).values.any { it.name == name }

    /** The lists shared with you: (name here, can you edit it). */
    fun sharedWithYou(c: Context): List<Pair<String, Boolean>> = mirrors(c).values.map { it.name to !it.view }

    // ------------------------------------------------------------------ syncing

    /** Runs [block] on the main thread (where the map engine expects its calls) and waits for it. */
    private fun <T> onMain(block: () -> T): T? {
        if (Looper.myLooper() == Looper.getMainLooper()) return block()
        val latch = CountDownLatch(1)
        var out: T? = null
        main.post {
            try {
                out = block()
            } finally {
                latch.countDown()
            }
        }
        latch.await(30, TimeUnit.SECONDS)
        return out
    }

    internal fun idOf(list: String, lat: Double, lon: Double, name: String): String {
        // in the same digits whatever the phone's language (a language that writes 19,3 would give every place a
        // new id, and the server would see each one deleted and added again)
        val key = "$list\n${"%.6f".format(java.util.Locale.ROOT, lat)}\n${"%.6f".format(java.util.Locale.ROOT, lon)}\n$name"
        return MessageDigest.getInstance("SHA-256").digest(key.toByteArray()).take(12).joinToString("") { "%02x".format(it) }
    }

    internal fun listIdOf(list: String) = "L" + MessageDigest.getInstance("SHA-256").digest(list.toByteArray()).take(12).joinToString("") { "%02x".format(it) }

    // Lint can't see that onMain and PlentyEngine.run hand the engine's calls to the main thread
    @android.annotation.SuppressLint("ThreadConstraint")
    fun maybeSync(context: Context, force: Boolean = false, done: ((String?) -> Unit)? = null) {
        val app = context.applicationContext
        // Saved places live in the map engine. Until the map is open (a background sync Android started on its
        // own, the first-start welcome, the app still starting), there's nothing to sync with: skip. The map
        // syncs as soon as it's open (MwmActivity.onResume).
        if (!PlentyEngine.ready()) {
            done?.invoke(null)
            return
        }
        val client = Connect.client(app)
        if (!client.isJoined || (!force && System.currentTimeMillis() - Connect.lastSync(app) < EVERY) || !running.compareAndSet(false, true)) {
            Thread { if (PlentyEngine.waitForPlaces()) forgetPending(app) }.start()
            done?.invoke(null)
            return
        }
        Thread {
            var loaded = false
            notKept.clear()
            val problem = try {
                // Your places load in the background after the engine starts (a cold start: MwmActivity.onResume
                // comes first). Until they have, the lists here are empty or half there, and sending them would take
                // that as you having deleted places.
                loaded = PlentyEngine.waitForPlaces()
                if (loaded) {
                    forgetPending(app)
                    if (Connect.sends(app, PLACES)) {
                        migrate(app)
                        // your own places from an old install of Maps (a reinstall, the old app ID) or an old phone,
                        // back here before anything is sent
                        val back = ConnectRestore.run(app, client, Restorer(app, client))
                        if (back.restored > 0 || back.failed > 0) android.util.Log.i("PlentyMapsSync", "Your own places back: ${back.restored}, couldn't: ${back.failed}")
                        push(app, client)
                        sendMirrorChanges(app, client)
                        sendOtherChanges(app, client)
                        pull(app, client)
                        clearFormer(app)
                    }
                    Connect.setLastSync(app, System.currentTimeMillis())
                }
                summary(app, notKept.toList())
            } catch (e: Exception) {
                e.message ?: e.javaClass.simpleName
            } finally {
                running.set(false)
            }
            if (loaded || problem != null) Connect.setLastProblem(app, problem)
            done?.invoke(problem)
        }.start()
    }

    /**
     * Your own places coming back (ConnectRestore): from an old install of Maps on this phone (a reinstall, the old
     * family.plenty app) or an old phone that's off the server. Each comes back into its own list, or the one new
     * places go in if it had none. Never twice: a place with the same name in the same spot, or a list with the same
     * name, already here is the one it becomes. Nothing here or on the server is deleted or changed, except a place
     * or list this made itself and the server then wouldn't move ([discard]).
     */
    private class Restorer(private val app: Context, private val client: ConnectClient) : ConnectRestore.App {
        override val collections = listOf(PLACES)

        private val mirrorNames = mirrors(app).values.map { it.name }.toSet()
        private val madePlaces = HashMap<String, Long>() // local id -> bookmark id
        private val madeLists = HashMap<String, Long>() // local id -> category id
        /** What's on the phone, read once (thousands of places would be slow to read for each one coming back). */
        private val here = HashSet<String>()
        private val byPlace = HashMap<String, String>() // name and position -> its local id
        private var read = false

        private fun placeKey(name: String, lat: Double, lon: Double) = "$name\n${"%.6f".format(java.util.Locale.ROOT, lat)}\n${"%.6f".format(java.util.Locale.ROOT, lon)}"

        /** Main thread. */
        private fun readPhone() {
            if (read) return
            read = true
            for (cat in BookmarkManager.INSTANCE.categories) {
                if (cat.name in mirrorNames) continue
                here.add(listIdOf(cat.name))
                readList(cat.id).forEach {
                    val id = idOf(it.list, it.lat, it.lon, it.name)
                    here.add(id)
                    byPlace.putIfAbsent(placeKey(it.name, it.lat, it.lon), id)
                }
            }
        }

        override fun isHere(change: ConnectPull.Change, localId: String) = PlentyEngine.run(app) { readPhone(); localId in here }

        override fun restore(change: ConnectPull.Change): String? = try {
            restoreOne(change)
        } catch (e: Exception) {
            android.util.Log.w("PlentyMapsSync", "A place couldn't come back: ${e.javaClass.simpleName}")
            throw e
        }

        private fun restoreOne(change: ConnectPull.Change): String? {
            val d = change.data ?: return null
            if (change.collection != PLACES) return null
            fun str(k: String) = (d[k] as? JsonPrimitive)?.contentOrNull
            return PlentyEngine.run(app) {
                readPhone()
                val bm = BookmarkManager.INSTANCE
                fun listNamed(n: String) = bm.categories.firstOrNull { it.name == n }?.id ?: madeLists[listIdOf(n)]
                if (str("kind") == "list") {
                    val name = str("name")?.trim()?.take(80)?.takeIf { it.isNotEmpty() && it !in mirrorNames } ?: return@run null
                    if (listNamed(name) == null) madeLists[listIdOf(name)] = bm.createCategory(name)
                    return@run listIdOf(name)
                }
                val lat = (d["lat"] as? JsonPrimitive)?.doubleOrNull ?: return@run null
                val lon = (d["lon"] as? JsonPrimitive)?.doubleOrNull ?: return@run null
                if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return@run null
                val name = str("name").orEmpty().take(300)
                // the same place already here (a reinstall sent it again first, or it's in another list): that one
                byPlace[placeKey(name, lat, lon)]?.let { return@run it }
                // its list: by the list's record (already moved onto this install's name), then by name
                val byRecord = str("listId")?.let { ConnectRestore.localIdOf(client, it) }?.let { lid -> bm.categories.firstOrNull { listIdOf(it.name) == lid }?.name }
                val listName = byRecord ?: str("list")?.trim()?.take(80)?.takeIf { it.isNotEmpty() && it !in mirrorNames }
                // its list, made if it isn't here; a place that had none goes in your first list (or a new one)
                val catId = if (listName != null) {
                    listNamed(listName) ?: bm.createCategory(listName).also { madeLists[listIdOf(listName)] = it }
                } else {
                    bm.categories.firstOrNull { it.name !in mirrorNames }?.id ?: app.getString(R.string.pm_restored_list).let { n ->
                        listNamed(n) ?: bm.createCategory(n).also { madeLists[listIdOf(n)] = it }
                    }
                }
                val color = (d["color"] as? JsonPrimitive)?.intOrNull ?: 0
                val bid = PlentyBookmarks.add(catId, lat, lon, name, color, (str("notes") ?: str("note")).orEmpty().take(5000)) ?: return@run null
                val info = bm.getBookmarkInfo(bid)
                val cat = bm.getCategoryById(catId)
                if (info == null || cat == null) return@run null
                idOf(cat.name, info.lat, info.lon, info.name).also {
                    madePlaces[it] = bid
                    here.add(it)
                    byPlace[placeKey(name, lat, lon)] = it
                }
            }
        }

        override fun discard(change: ConnectPull.Change, localId: String) {
            PlentyEngine.run(app) {
                val bm = BookmarkManager.INSTANCE
                madePlaces.remove(localId)?.let { bm.deleteBookmark(it) }
                byPlace.values.removeAll { it == localId }
                here.remove(localId)
                madeLists.remove(localId)?.let { id -> if ((bm.getCategoryById(id)?.size() ?: 1) == 0) bm.deleteCategory(id) }
            }
        }
    }

    /** 0.6's "… · Household" lists (only ever copies) go, and come back from the server the 0.7 way. */
    private fun migrate(app: Context) {
        val p = prefs(app)
        if (p.getBoolean("migrated_v07", false)) return
        onMain {
            val bm = BookmarkManager.INSTANCE
            bm.categories.filter { it.name.endsWith(OLD_SUFFIX) }.forEach { bm.deleteCategory(it.id) }
        }
        p.edit().apply { p.all.keys.filter { it.startsWith("rec.") }.forEach { remove(it) } }.putBoolean("migrated_v07", true).apply()
        shares(app)
    }

    private class Saved(val list: String, val name: String, val lat: Double, val lon: Double, val notes: String, val color: Int)

    private fun readList(catId: Long): List<Saved> {
        val bm = BookmarkManager.INSTANCE
        val cat = bm.getCategoryById(catId) ?: return emptyList()
        val out = ArrayList<Saved>()
        for (pos in 0 until cat.bookmarksCount) {
            val id = bm.getBookmarkIdByPosition(cat.id, pos)
            val info = bm.getBookmarkInfo(id) ?: continue
            out.add(Saved(cat.name, info.name, info.lat, info.lon, bm.getBookmarkDescription(id), bm.getBookmarkColor(id)))
        }
        return out
    }

    /** Your own lists and their places, each list shared its own way (its places go with it). */
    private fun push(app: Context, client: ConnectClient) {
        val prefix = (client.deviceId ?: return).take(12) + "."
        val mirrorNames = mirrors(app).values.map { it.name }.toSet()
        val lists = onMain {
            BookmarkManager.INSTANCE.categories.filter { it.name !in mirrorNames && !isLocal(app, it.name) }.map { it.name to readList(it.id) }
        } ?: return
        // Your other phone's places here are that phone's records: one copy each on the server, never two
        // (and, right after joining again, the ones it had before leaving: they are still here and still that phone's,
        // and the pull that says so comes after this push)
        val others = others(app).values + formerOthers(app)
        val otherListNames = otherLists(app).values.toSet() + formerOtherLists(app)
        fun theirs(list: String, p: Saved) = others.any { it.list == list && it.place.name == p.name && it.place.near(p.lat, p.lon) }
        val own = lists.map { (list, places) -> list to places.filterNot { theirs(list, it) } }
        val records = LinkedHashMap<String, JsonObject>()
        val shareOf = HashMap<String, String>()
        for ((list, places) in own) {
            // a list your other phone made, with nothing of this phone's in it: that phone sends it
            if (places.isEmpty() && list in otherListNames) continue
            val lid = listIdOf(list)
            records[lid] = buildJsonObject {
                put("kind", "list")
                put("name", list)
            }
            shareOf[lid] = shareOf(app, list)
        }
        for ((list, places) in own) for (p in places) {
            val id = idOf(p.list, p.lat, p.lon, p.name)
            records[id] = buildJsonObject {
                put("name", p.name)
                put("list", p.list)
                put("listId", prefix + listIdOf(list))
                put("lat", p.lat)
                put("lon", p.lon)
                put("notes", p.notes)
                put("color", p.color)
            }
            shareOf[id] = shareOf(app, list)
        }
        val result = ConnectPush(app, client).push(PLACES, records) { shareOf[it] ?: Sharing.PRIVATE }
        for (problem in result.problems) noteNotKept((records[problem.localId]?.get("name") as? JsonPrimitive)?.contentOrNull, problem)
    }

    // ------------------------------------------------------------------ your other phones

    /**
     * One of your places that your other phone sends: its list here, its list's record, and what it was when last in
     * step. Two phones on one Plenty Connect account show each other's places this way, with one copy of each on
     * the server: a change made here goes to that phone's record ([sendOtherChanges]), one made there comes here.
     */
    class Other(val list: String, val listId: String, val place: Place)

    private fun others(c: Context): MutableMap<String, Other> = others(c, OTHERS)

    private fun others(c: Context, key: String): MutableMap<String, Other> {
        val o = try {
            JSONObject(prefs(c).getString(key, "{}")!!)
        } catch (_: Exception) {
            JSONObject()
        }
        val out = LinkedHashMap<String, Other>()
        for (id in o.keys()) {
            val p = o.optJSONObject(id) ?: continue
            out[id] = Other(p.optString("l"), p.optString("li"),
                Place(p.optString("n"), p.optDouble("a"), p.optDouble("o"), p.optString("d"), p.optInt("c"), p.optLong("r")))
        }
        return out
    }

    private fun saveOthers(c: Context, all: Map<String, Other>) {
        val o = JSONObject()
        all.forEach { (id, x) ->
            val p = x.place
            o.put(id, JSONObject().put("l", x.list).put("li", x.listId).put("n", p.name).put("a", p.lat).put("o", p.lon).put("d", p.notes).put("c", p.color).put("r", p.rev))
        }
        prefs(c).edit().putString(OTHERS, o.toString()).apply()
    }

    private fun formerOthers(c: Context): List<Other> = others(c, FORMER).values.toList()

    private fun formerOtherLists(c: Context): Set<String> = otherLists(c, FORMER_LISTS).values.toSet()

    /** The first sync after joining again has pulled: your other phones' places are known again, so what was kept from before leaving can go. */
    private fun clearFormer(c: Context) {
        val p = prefs(c)
        if (p.contains(FORMER) || p.contains(FORMER_LISTS)) p.edit().remove(FORMER).remove(FORMER_LISTS).apply()
    }

    private fun otherLists(c: Context): MutableMap<String, String> = otherLists(c, OTHER_LISTS)

    private fun otherLists(c: Context, key: String): MutableMap<String, String> {
        val o = try {
            JSONObject(prefs(c).getString(key, "{}")!!)
        } catch (_: Exception) {
            JSONObject()
        }
        return o.keys().asSequence().associateWith { o.getString(it) }.toMutableMap()
    }

    private fun saveOtherLists(c: Context, all: Map<String, String>) {
        prefs(c).edit().putString(OTHER_LISTS, JSONObject(all as Map<*, *>).toString()).apply()
    }

    /** A record one of your Plenty Maps sent: its device's first 12 letters, a dot, then its own id. */
    internal fun isDeviceRecord(id: String) = id.length > 13 && id[12] == '.' && !id.startsWith("pl_")

    /** Your other phone's places, changed or deleted here: to its records on the server (the last change wins). */
    private fun sendOtherChanges(app: Context, client: ConnectClient) {
        val all = others(app)
        val lists = otherLists(app)
        if (all.isEmpty() && lists.isEmpty()) return
        val names = all.values.map { it.list }.toSet() + lists.values
        val now = onMain {
            val bm = BookmarkManager.INSTANCE
            names.associateWith { n -> bm.categories.firstOrNull { it.name == n }?.let { readList(it.id) } }
        } ?: return
        val changes = ArrayList<JsonObject>()
        val what = ArrayList<Pair<String, Place?>>() // which record, what it is now (null: deleted)
        for ((list, entries) in all.entries.groupBy { it.value.list }) {
            // the whole list deleted here: its places too
            val left = now[list]?.toMutableList() ?: mutableListOf()
            for ((sid, o) in entries) {
                val was = o.place
                val match = left.firstOrNull { was.near(it.lat, it.lon) && it.name == was.name } ?: left.firstOrNull { was.near(it.lat, it.lon) }
                if (match == null) {
                    changes.add(buildJsonObject { put("c", PLACES); put("id", sid); put("base", was.rev); put("deleted", true) })
                    what.add(sid to null)
                    continue
                }
                left.remove(match)
                val p = Place(match.name, match.lat, match.lon, match.notes, match.color, was.rev)
                if (!p.same(was)) {
                    changes.add(buildJsonObject {
                        put("c", PLACES)
                        put("id", sid)
                        put("base", was.rev)
                        put("data", buildJsonObject {
                            put("name", p.name)
                            put("list", list)
                            put("listId", o.listId)
                            put("lat", p.lat)
                            put("lon", p.lon)
                            put("notes", p.notes)
                            put("color", p.color)
                        })
                    })
                    what.add(sid to p)
                }
            }
        }
        // a list your other phone made, deleted here with everything in it
        val goneLists = lists.filter { (_, name) -> now[name] == null && all.values.none { it.list == name } }.keys
        for (lid in goneLists) changes.add(buildJsonObject { put("c", PLACES); put("id", lid); put("base", 0); put("deleted", true) })
        if (changes.isEmpty()) return
        val results = client.call("POST", "/api/v1/sync", buildJsonObject {
            put("lastWins", true)
            put("changes", JsonArray(changes))
        }).jsonObject["results"]?.jsonArray ?: return
        var refused = false
        results.forEachIndexed { i, e ->
            val r = e.jsonObject
            val ok = r["ok"]?.jsonPrimitive?.booleanOrNull == true
            if (i >= what.size) {
                if (ok) goneLists.elementAtOrNull(i - what.size)?.let { lists.remove(it) }
                return@forEachIndexed
            }
            val (sid, p) = what[i]
            if (!ok) {
                refused = true
                noteNotKept(p?.name, org.plentysoftware.connect.ConnectProblem.of(r, sid, PLACES, ""))
                return@forEachIndexed
            }
            val rev = r["rev"]?.jsonPrimitive?.longOrNull ?: 0
            val o = all[sid] ?: return@forEachIndexed
            if (p == null) all.remove(sid) else all[sid] = Other(o.list, o.listId, Place(p.name, p.lat, p.lon, p.notes, p.color, rev))
        }
        saveOthers(app, all)
        saveOtherLists(app, lists)
        // turned down (that phone's record moved on): the server's copy is put back
        if (refused) ConnectPull(app, client, PULL).reset()
    }

    /**
     * Your other phones' lists and places, from a page of the pull (main thread): new and changed ones first, then
     * deleted ones (so a place renamed there, which comes as a new record and a deleted one, isn't put in the
     * recycle bin here). A place that's here already is the same place: whichever phone sent it first keeps sending
     * it (the smaller record id when both did), so the server has one copy.
     */
    private fun fromOtherPhones(app: Context, client: ConnectClient, prefix: String, batch: List<ConnectPull.Change>, mirrorNames: Set<String>) {
        if (batch.isEmpty()) return
        val bm = BookmarkManager.INSTANCE
        val others = others(app)
        val lists = otherLists(app)
        val sent = ConnectPush.sentIds(app, PLACES)
        fun catOf(name: String) = bm.categories.firstOrNull { it.name == name }
        fun catFor(name: String) = catOf(name)?.id ?: bm.createCategory(name)
        fun str(d: JsonObject, k: String) = (d[k] as? JsonPrimitive)?.contentOrNull
        for (ch in batch.filter { !it.deleted && it.data != null }) {
            val d = ch.data!!
            if (str(d, "kind") == "list") {
                val name = str(d, "name")?.trim()?.take(80)?.takeIf { it.isNotEmpty() && it !in mirrorNames } ?: continue
                lists[ch.id] = name
                catFor(name)
                continue
            }
            if (str(d, "kind") != null) continue
            val lat = (d["lat"] as? JsonPrimitive)?.doubleOrNull ?: continue
            val lon = (d["lon"] as? JsonPrimitive)?.doubleOrNull ?: continue
            if (lat !in -90.0..90.0 || lon !in -180.0..180.0) continue
            val listId = str(d, "listId").orEmpty()
            val listName = str(d, "list")?.trim()?.take(80)?.takeIf { it.isNotEmpty() && it !in mirrorNames }
                ?: lists[listId]
                ?: bm.categories.firstOrNull { it.name !in mirrorNames }?.name
                ?: app.getString(R.string.pm_restored_list)
            val p = Place(str(d, "name").orEmpty().take(300), lat, lon, (str(d, "notes") ?: str(d, "note")).orEmpty().take(5000), (d["color"] as? JsonPrimitive)?.intOrNull ?: 0, ch.rev)
            val known = others[ch.id]
            if (known != null) {
                if (!(known.list == listName && known.place.same(p))) {
                    // changed on your other phone: the same here
                    val at = catOf(known.list)?.let { findAt(it.id, known.place) }
                    if (at != null && known.list == listName && known.place.near(p.lat, p.lon)) bm.setBookmarkParams(at, p.name, p.color, p.notes)
                    else {
                        at?.let { bm.deleteBookmark(it) }
                        PlentyBookmarks.add(catFor(listName), p.lat, p.lon, p.name, p.color, p.notes)
                    }
                }
                others[ch.id] = Other(listName, listId, p)
                continue
            }
            // new here: the same place already here (in its list, or another of yours) is it
            val inList = catOf(listName)?.let { c -> findAt(c.id, p, sameName = true)?.let { c to it } }
            val here = inList ?: bm.categories.filter { it.name !in mirrorNames }.firstNotNullOfOrNull { c -> findAt(c.id, p, sameName = true)?.let { c to it } }
            if (here != null) {
                val (cat, bid) = here
                val info = bm.getBookmarkInfo(bid)
                val mine = info?.let { prefix + idOf(cat.name, it.lat, it.lon, it.name) }
                // this phone sent it first: it keeps sending it, and the other phone stops sending its copy
                if (mine != null && mine in sent && mine < ch.id) continue
                others[ch.id] = Other(cat.name, listId, p)
                continue
            }
            if (PlentyBookmarks.add(catFor(listName), p.lat, p.lon, p.name, p.color, p.notes) != null) others[ch.id] = Other(listName, listId, p)
        }
        for (ch in batch.filter { it.deleted || it.data == null }) {
            lists.remove(ch.id)?.let { name ->
                // a list deleted on your other phone: gone here too once nothing's left in it
                val cat = catOf(name)
                if (cat != null && cat.bookmarksCount == 0 && cat.tracksCount == 0 && others.values.none { it.list == name } && name !in lists.values) bm.deleteCategory(cat.id)
                continue
            }
            val known = others.remove(ch.id) ?: continue
            // still sent by another of your phones (a reinstall moves its records to its new name): it stays
            if (others.values.any { it.list == known.list && it.place.name == known.place.name && it.place.near(known.place.lat, known.place.lon) }) continue
            val cat = catOf(known.list) ?: continue
            val at = findAt(cat.id, known.place) ?: continue
            // deleted on your other phone: the recycle bin here too, unless it was only renamed (a place is still there)
            val renamed = (0 until cat.bookmarksCount).map { bm.getBookmarkIdByPosition(cat.id, it) }
                .any { it != at && bm.getBookmarkInfo(it)?.let { i -> known.place.near(i.lat, i.lon) } == true }
            if (!renamed) PlentyMapsShare.binPlace(app, at)
            bm.deleteBookmark(at)
        }
        saveOthers(app, others)
        saveOtherLists(app, lists)
    }

    /** The place in a list that's [p] (at its spot, by name first), or null. Main thread. */
    private fun findAt(catId: Long, p: Place, sameName: Boolean = false): Long? {
        val bm = BookmarkManager.INSTANCE
        val cat = bm.getCategoryById(catId) ?: return null
        var fallback: Long? = null
        for (pos in 0 until cat.bookmarksCount) {
            val id = bm.getBookmarkIdByPosition(cat.id, pos)
            val info = bm.getBookmarkInfo(id) ?: continue
            if (!p.near(info.lat, info.lon)) continue
            if (info.name == p.name) return id
            if (fallback == null) fallback = id
        }
        return if (sameName) null else fallback
    }

    /** Places added, changed or deleted here in lists shared with you that you can edit: up to the server. */
    private fun sendMirrorChanges(app: Context, client: ConnectClient) {
        val all = mirrors(app)
        val editable = all.values.filter { !it.view }
        if (editable.isEmpty()) return
        val now = onMain {
            val bm = BookmarkManager.INSTANCE
            editable.associate { m -> m.id to (bm.categories.firstOrNull { it.name == m.name }?.let { readList(it.id) }) }
        } ?: return
        val changes = ArrayList<JsonObject>()
        val what = ArrayList<Triple<Mirror, String, Place?>>() // which list, which record, what it is now (null: deleted)
        for (m in editable) {
            val here = now[m.id] ?: continue // the whole list was deleted here: it comes back from the server
            val left = here.toMutableList()
            for ((pid, was) in m.places) {
                val match = left.firstOrNull { was.near(it.lat, it.lon) && it.name == was.name } ?: left.firstOrNull { was.near(it.lat, it.lon) }
                if (match == null) {
                    changes.add(buildJsonObject { put("c", PLACES); put("id", pid); put("base", was.rev); put("deleted", true) })
                    what.add(Triple(m, pid, null))
                    continue
                }
                left.remove(match)
                val p = Place(match.name, match.lat, match.lon, match.notes, match.color, was.rev)
                if (!p.same(was)) {
                    changes.add(placeChange(pid, was.rev, m, p))
                    what.add(Triple(m, pid, p))
                }
            }
            for (n in left) {
                val pid = "pl_" + UUID.randomUUID().toString().replace("-", "").take(16)
                val p = Place(n.name, n.lat, n.lon, n.notes, n.color, 0)
                changes.add(placeChange(pid, 0, m, p))
                what.add(Triple(m, pid, p))
            }
        }
        if (changes.isEmpty()) return
        val body = buildJsonObject {
            put("lastWins", true)
            put("changes", JsonArray(changes))
        }
        val results = client.call("POST", "/api/v1/sync", body).jsonObject["results"]?.jsonArray ?: return
        var refused = false
        results.forEachIndexed { i, e ->
            val r = e.jsonObject
            val (m, pid, p) = what.getOrNull(i) ?: return@forEachIndexed
            if (r["ok"]?.jsonPrimitive?.booleanOrNull != true) {
                refused = true
                noteNotKept(p?.name, org.plentysoftware.connect.ConnectProblem.of(r, pid, PLACES, ""))
                return@forEachIndexed
            }
            val rev = r["rev"]?.jsonPrimitive?.longOrNull ?: 0
            if (p == null) m.places.remove(pid) else m.places[pid] = Place(p.name, p.lat, p.lon, p.notes, p.color, rev)
        }
        saveMirrors(app, all)
        // turned down (it's view only now, or gone): the server's copy is put back
        if (refused) ConnectPull(app, client, PULL).reset()
    }

    private fun placeChange(pid: String, base: Long, m: Mirror, p: Place) = buildJsonObject {
        put("c", PLACES)
        put("id", pid)
        put("base", base)
        put("data", buildJsonObject {
            put("name", p.name)
            put("list", m.name.substringBeforeLast(" · "))
            put("listId", m.id)
            put("lat", p.lat)
            put("lon", p.lon)
            put("notes", p.notes)
            put("color", p.color)
        })
    }

    private fun ownerName(c: Context, owner: String): String = when (owner) {
        "household" -> c.getString(R.string.pm_household_name)
        else -> Connect.client(c).people.toMap()[owner] ?: c.getString(R.string.pm_someone)
    }

    private fun pull(app: Context, client: ConnectClient) {
        val me = client.personId
        val prefix = client.deviceId?.take(12)?.plus(".") ?: return
        val all = mirrors(app)
        val adopt = ArrayList<JsonObject>() // others' places added to your lists: yours now (sent up as yours next time)
        ConnectPull(app, client, PULL).pull(listOf(PLACES)) { changes ->
            onMain {
                val bm = BookmarkManager.INSTANCE
                fun catFor(name: String) = bm.categories.firstOrNull { it.name == name }?.id ?: bm.createCategory(name)
                // your other phones' lists and places, taken after the rest of the page
                val fromOther = ArrayList<ConnectPull.Change>()
                for (ch in changes) {
                    val d: JsonObject? = ch.data
                    val kind = d?.get("kind")?.jsonPrimitive?.contentOrNull
                    if (ch.owner == me) {
                        // yours: a change someone you shared with (or your other phone) made; yours from this phone
                        // are already here
                        if (ch.id.startsWith(prefix)) {
                            theirChangeToYours(app, ch, prefix)
                            continue
                        }
                        // sent by your other phone (or an old install ConnectRestore didn't take): shown here too
                        if (isDeviceRecord(ch.id)) {
                            fromOther.add(ch)
                            continue
                        }
                        if (kind == "list") continue
                        if (!ch.deleted && d != null) {
                            val lid = d["listId"]?.jsonPrimitive?.contentOrNull ?: continue
                            // added by someone you shared a list with: in a list of this phone's, it becomes this
                            // phone's (the adopt below); in your other phone's list, that phone takes it
                            if (!lid.startsWith(prefix)) continue
                            val list = d["list"]?.jsonPrimitive?.contentOrNull ?: continue
                            if (addPlace(catFor(list), d)) adopt.add(buildJsonObject { put("c", PLACES); put("id", ch.id); put("base", ch.rev); put("deleted", true) })
                        }
                        continue
                    }
                    if (kind == "list") {
                        val known = all[ch.id]
                        if (ch.deleted || d == null) {
                            if (known != null) {
                                bm.categories.firstOrNull { it.name == known.name }?.let { bm.deleteCategory(it.id) }
                                all.remove(ch.id)
                            }
                            continue
                        }
                        val view = !Sharing.canEdit(ch.share, ch.owner, me)
                        val wanted = (d["name"]?.jsonPrimitive?.contentOrNull ?: "Places").take(80) + " · " + ownerName(app, ch.owner)
                        if (known != null && known.name != wanted) {
                            bm.categories.firstOrNull { it.name == known.name }?.let { bm.setCategoryName(it.id, wanted) }
                        }
                        catFor(wanted)
                        all[ch.id] = Mirror(ch.id, wanted, ch.owner, ch.share, view, known?.places ?: HashMap())
                        continue
                    }
                    // a place in a list shared with you
                    val lid = d?.get("listId")?.jsonPrimitive?.contentOrNull
                    val m = (lid?.let { all[it] }) ?: all.values.firstOrNull { ch.id in it.places }
                    val was = all.values.firstNotNullOfOrNull { mm -> mm.places[ch.id]?.let { mm to it } }
                    if (was != null) {
                        val (wm, wp) = was
                        bm.categories.firstOrNull { it.name == wm.name }?.let { removeAt(it.id, wp) }
                        wm.places.remove(ch.id)
                    }
                    if (ch.deleted || d == null || m == null) continue
                    val name = d["name"]?.jsonPrimitive?.contentOrNull.orEmpty().take(300)
                    val lat = d["lat"]?.jsonPrimitive?.doubleOrNull ?: continue
                    val lon = d["lon"]?.jsonPrimitive?.doubleOrNull ?: continue
                    if (lat !in -90.0..90.0 || lon !in -180.0..180.0) continue
                    val notes = d["notes"]?.jsonPrimitive?.contentOrNull.orEmpty().take(5000)
                    val color = d["color"]?.jsonPrimitive?.intOrNull ?: 0
                    if (!addPlace(catFor(m.name), d)) continue
                    m.places[ch.id] = Place(name, lat, lon, notes, color, ch.rev)
                }
                fromOtherPhones(app, client, prefix, fromOther, all.values.map { it.name }.toSet())
            }
            saveMirrors(app, all)
        }
        if (adopt.isNotEmpty()) {
            try {
                client.call("POST", "/api/v1/sync", buildJsonObject { put("lastWins", true); put("changes", JsonArray(adopt)) })
            } catch (_: Exception) {
            }
            org.plentysoftware.connect.ConnectSync.soon(app)
        }
    }

    /** Adds a place from the server to a list here. */
    private fun addPlace(catId: Long, d: JsonObject): Boolean {
        val bm = BookmarkManager.INSTANCE
        val lat = d["lat"]?.jsonPrimitive?.doubleOrNull ?: return false
        val lon = d["lon"]?.jsonPrimitive?.doubleOrNull ?: return false
        if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return false
        return PlentyBookmarks.add(
            catId, lat, lon, d["name"]?.jsonPrimitive?.contentOrNull.orEmpty().take(300), d["color"]?.jsonPrimitive?.intOrNull ?: 0,
            d["notes"]?.jsonPrimitive?.contentOrNull.orEmpty().take(5000),
        ) != null
    }

    private fun removeAt(catId: Long, p: Place) {
        val bm = BookmarkManager.INSTANCE
        val cat = bm.getCategoryById(catId) ?: return
        var fallback: Long? = null
        for (pos in 0 until cat.bookmarksCount) {
            val id = bm.getBookmarkIdByPosition(cat.id, pos)
            val info = bm.getBookmarkInfo(id) ?: continue
            if (p.near(info.lat, info.lon)) {
                if (info.name == p.name) {
                    bm.deleteBookmark(id)
                    return
                }
                if (fallback == null) fallback = id
            }
        }
        fallback?.let { bm.deleteBookmark(it) }
    }

    /**
     * One of your places, changed or deleted by someone you shared its list with or by your other phone: the same
     * here. A deleted place goes to the recycle bin; a list of yours deleted on your other phone goes once it's empty.
     */
    private fun theirChangeToYours(app: Context, ch: ConnectPull.Change, prefix: String) {
        val bm = BookmarkManager.INSTANCE
        val local = ch.id.removePrefix(prefix)
        val d = ch.data
        if (d?.get("kind")?.jsonPrimitive?.contentOrNull == "list") return
        if ((ch.deleted || d == null) && local.startsWith("L")) {
            bm.categories.firstOrNull { listIdOf(it.name) == local }?.let { cat ->
                if (cat.bookmarksCount == 0 && cat.tracksCount == 0) bm.deleteCategory(cat.id)
            }
            return
        }
        // what this phone stopped sending itself (a list now kept on this phone only, or a place your other phone
        // sends): not deleted here
        val others = if (ch.deleted || d == null) others(app).values else emptyList()
        for (cat in bm.categories) {
            for (pos in 0 until cat.bookmarksCount) {
                val id = bm.getBookmarkIdByPosition(cat.id, pos)
                val info = bm.getBookmarkInfo(id) ?: continue
                if (idOf(cat.name, info.lat, info.lon, info.name) != local) continue
                if (ch.deleted || d == null) {
                    if (isLocal(app, cat.name) || others.any { it.list == cat.name && it.place.name == info.name && it.place.near(info.lat, info.lon) }) return
                    PlentyMapsShare.binPlace(app, id)
                    bm.deleteBookmark(id)
                    return
                }
                val name = d["name"]?.jsonPrimitive?.contentOrNull.orEmpty().take(300)
                val notes = d["notes"]?.jsonPrimitive?.contentOrNull.orEmpty().take(5000)
                val color = d["color"]?.jsonPrimitive?.intOrNull ?: 0
                val lat = d["lat"]?.jsonPrimitive?.doubleOrNull ?: info.lat
                val lon = d["lon"]?.jsonPrimitive?.doubleOrNull ?: info.lon
                if (name == info.name && notes == bm.getBookmarkDescription(id) && color == bm.getBookmarkColor(id) &&
                    kotlin.math.abs(lat - info.lat) < 1e-6 && kotlin.math.abs(lon - info.lon) < 1e-6
                ) return
                if (kotlin.math.abs(lat - info.lat) < 1e-6 && kotlin.math.abs(lon - info.lon) < 1e-6) {
                    bm.setBookmarkParams(id, name, color, notes)
                } else {
                    bm.deleteBookmark(id)
                    addPlace(cat.id, d)
                }
                return
            }
        }
    }

    private const val FORGET = "forget_lists"

    /**
     * After leaving the server: the lists shared with you go from this phone; yours stay, shared with nobody.
     * Leaving can be said by another Plenty app while the map isn't open, so the lists to take away are noted
     * first and taken away once it is ([forgetPending], before any sync could bring them back).
     */
    fun forget(context: Context) {
        val app = context.applicationContext
        val names = mirrors(app).values.map { it.name }.toSet() + prefs(app).getStringSet(FORGET, emptySet())!!
        // Your other phones' places stay on this phone (as yours) and are still on the server as that phone's. Joining
        // again must not send them as this phone's own before the pull has shown they are that phone's: keep what
        // they were until it has. (Leaving twice keeps the first.)
        val p = prefs(app)
        val former = p.getString(OTHERS, null)?.takeIf { it != "{}" } ?: p.getString(FORMER, null)
        val formerLists = p.getString(OTHER_LISTS, null)?.takeIf { it != "{}" } ?: p.getString(FORMER_LISTS, null)
        p.edit().remove(MIRRORS).remove(OTHERS).remove(OTHER_LISTS).putString(FORMER, former).putString(FORMER_LISTS, formerLists).putStringSet(FORGET, names).commit()
        lists(app).edit().putString(SHARES, "{}").apply()
        ConnectPull(app, Connect.client(app), PULL).reset()
        forgetPending(app)
    }

    /** Takes away the lists shared with you that [forget] noted, once the map is open. */
    private fun forgetPending(app: Context) {
        val names = prefs(app).getStringSet(FORGET, emptySet())!!.toSet()
        if (names.isEmpty() || !PlentyEngine.ready()) return
        val gone = onMain {
            val bm = BookmarkManager.INSTANCE
            bm.categories.filter { it.name in names }.forEach { bm.deleteCategory(it.id) }
            true
        }
        if (gone == true) prefs(app).edit().remove(FORGET).apply()
    }
}
