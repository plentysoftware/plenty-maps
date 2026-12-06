package org.plentysoftware.maps

import android.content.Context
import app.organicmaps.R
import app.organicmaps.sdk.bookmarks.data.BookmarkManager
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import org.plentysoftware.sync.FileRef
import org.plentysoftware.sync.PlentySyncSource
import java.io.File
import java.util.Locale

/**
 * "Sync with your other phone" and "Sync through a folder" (Settings › Plenty Connect › Other ways to sync): your
 * lists, saved places, tracks and Home and Work, kept the same on your own phones without a server. Map regions
 * aren't sent (they're big: each phone downloads its own, or gets them from Plenty Connect).
 *
 * Records are the same shape as Plenty Maps' Plenty Connect records ([PlentyMapsSync]):
 *  - "places": lists ({kind: "list", name}), places ({name, list, listId, lat, lon, notes, color}), and Home and
 *    Work ({kind: "home" | "work", name, lat, lon});
 *  - "tracks": {name, list, listId, color, description, length, file: {hash, size}}. The track's points go as a file
 *    (by its hash, so a track is sent once however often it's renamed or recoloured), made again on the other phone.
 *
 * A place's own id is worked out from what it is (its list, name and spot), the same on both phones, so the same
 * place saved on both is one place, and a place renamed on one phone moves to its new name on the other (it isn't
 * put in the recycle bin). Lists shared with you (someone else's) and lists kept on this phone only never go.
 */
object PlentyMapsPhoneSync : PlentySyncSource {
    const val PLACES = "places"
    const val TRACKS = "tracks"
    override val collections = listOf(PLACES, TRACKS)

    private const val HOME = "home"
    private const val WORK = "work"
    private const val PENDING = "plenty_maps_pending_tracks"
    private const val POINTS_TYPE = "text/plain"

    /** Places' spots in the record, to the 7th decimal (about a centimetre): reads back the same as it was written. */
    private fun round(v: Double) = Math.round(v * 1e7) / 1e7

    // ------------------------------------------------------------------ what's here

    override fun ready(context: Context) = PlentyEngine.ready()

    override fun records(context: Context, collection: String): Map<String, JsonObject> = when (collection) {
        PLACES -> places(context)
        TRACKS -> tracks(context)
        else -> emptyMap()
    }

    private fun ownLists(context: Context) = BookmarkManager.INSTANCE.categories.filter { !PlentyMapsSync.isMirror(context, it.name) }

    private fun places(context: Context): Map<String, JsonObject> = PlentyEngine.run(context) {
        val bm = BookmarkManager.INSTANCE
        val out = LinkedHashMap<String, JsonObject>()
        for (cat in ownLists(context)) {
            val list = cat.name
            val local = PlentyMapsSync.isLocal(context, list)
            out[PlentyMapsSync.listIdOf(list)] = buildJsonObject {
                put("kind", "list")
                put("name", list)
                if (local) put("local", true)
            }
            for (pos in 0 until cat.bookmarksCount) {
                val id = bm.getBookmarkIdByPosition(cat.id, pos)
                val info = bm.getBookmarkInfo(id) ?: continue
                out[PlentyMapsSync.idOf(list, info.lat, info.lon, info.name)] = buildJsonObject {
                    put("name", info.name)
                    put("list", list)
                    put("listId", PlentyMapsSync.listIdOf(list))
                    put("lat", round(info.lat))
                    put("lon", round(info.lon))
                    put("notes", bm.getBookmarkDescription(id))
                    put("color", bm.getBookmarkColor(id))
                    if (local) put("local", true)
                }
            }
        }
        for (which in listOf(HOME, WORK)) {
            val p = PlentyPlaces.get(context, which) ?: continue
            out[which] = buildJsonObject {
                put("kind", which)
                put("name", p.name)
                put("lat", round(p.lat))
                put("lon", round(p.lon))
            }
        }
        out
    }

    /** A track here: its engine id, its list, and its points file's hash and size. */
    private class Here(val trackId: Long, val list: String, val hash: String, val size: Long)

    /** Points files worked out already (engine track id and length -> hash, size): tracks rarely change. */
    private val known = HashMap<Pair<Long, Long>, Pair<String, Long>>()

    /** The tracks here by their own id ("T" + the points' hash). Main thread. */
    private fun tracksHere(context: Context): Map<String, Here> {
        val bm = BookmarkManager.INSTANCE
        val out = LinkedHashMap<String, Here>()
        for (cat in ownLists(context)) {
            for (pos in 0 until cat.tracksCount) {
                val tid = bm.getTrackIdByPosition(cat.id, pos)
                val length = try {
                    Math.round(BookmarkManager.nativeGetTrackStatistics(tid).length)
                } catch (_: Throwable) {
                    -1L
                }
                val cached = synchronized(known) { known[tid to length] }
                val file: Pair<String, Long>
                if (cached != null) file = cached
                else {
                    val points = PlentyBookmarks.trackPoints(tid) ?: continue
                    val bytes = pointsFile(points)
                    val made = FileRef.hashOf(bytes.inputStream()) to bytes.size.toLong()
                    synchronized(known) { known[tid to length] = made }
                    file = made
                }
                out["T${file.first}"] = Here(tid, cat.name, file.first, file.second)
            }
        }
        return out
    }

    private fun tracks(context: Context): Map<String, JsonObject> = PlentyEngine.run(context) {
        val bm = BookmarkManager.INSTANCE
        val out = LinkedHashMap<String, JsonObject>()
        for ((id, h) in tracksHere(context)) {
            val t = bm.getTrack(h.trackId)
            out[id] = buildJsonObject {
                put("name", t.name)
                put("list", h.list)
                put("listId", PlentyMapsSync.listIdOf(h.list))
                put("color", t.color)
                put("description", try { bm.getTrackDescription(h.trackId) } catch (_: Throwable) { "" })
                put("file", buildJsonObject {
                    put("hash", h.hash)
                    put("size", h.size)
                })
                if (PlentyMapsSync.isLocal(context, h.list)) put("local", true)
            }
        }
        // tracks from the other phone whose points haven't come yet: here as they were said to be
        for ((id, data) in pending(context)) if (id !in out) out[id] = data
        out
    }

    /** Lists kept on this phone only, and what's in them, never go (and are never deleted by the other phone). */
    override fun include(context: Context, collection: String, localId: String, data: JsonObject) =
        (data["local"] as? JsonPrimitive)?.contentOrNull != "true"

    /** The same place, list or track on both phones has the same id: one record, whichever phone saw it first. */
    override fun sharedIdOf(context: Context, collection: String, localId: String, data: JsonObject) = "maps.$collection.$localId"

    // ------------------------------------------------------------------ from the other phone

    private fun str(d: JsonObject, k: String) = (d[k] as? JsonPrimitive)?.contentOrNull

    override fun write(context: Context, collection: String, localId: String?, data: JsonObject): String? = when (collection) {
        PLACES -> PlentyEngine.run(context) { writePlace(context, localId, data) }
        TRACKS -> PlentyEngine.run(context) { writeTrack(context, localId, data) }
        else -> null
    }

    /** The list a record names (by its list id, then its name), made if it isn't here. Null for someone else's list. */
    private fun listFor(context: Context, data: JsonObject): Long? {
        val bm = BookmarkManager.INSTANCE
        val byId = str(data, "listId")?.let { lid -> bm.categories.firstOrNull { PlentyMapsSync.listIdOf(it.name) == lid } }
        if (byId != null) return if (PlentyMapsSync.isMirror(context, byId.name)) null else byId.id
        val name = str(data, "list")?.trim()?.take(80)?.takeIf { it.isNotEmpty() } ?: context.getString(R.string.pm_restored_list)
        if (PlentyMapsSync.isMirror(context, name)) return null
        return bm.categories.firstOrNull { it.name == name }?.id ?: bm.createCategory(name)
    }

    private class Spot(val catId: Long, val bookmarkId: Long, val list: String)

    /** The place here with this own id, if any. Main thread. */
    private fun findPlace(context: Context, localId: String): Spot? {
        val bm = BookmarkManager.INSTANCE
        for (cat in ownLists(context)) for (pos in 0 until cat.bookmarksCount) {
            val id = bm.getBookmarkIdByPosition(cat.id, pos)
            val info = bm.getBookmarkInfo(id) ?: continue
            if (PlentyMapsSync.idOf(cat.name, info.lat, info.lon, info.name) == localId) return Spot(cat.id, id, cat.name)
        }
        return null
    }

    private fun near(a: Double, b: Double) = kotlin.math.abs(a - b) < 1e-6

    private fun writePlace(context: Context, localId: String?, data: JsonObject): String? {
        val bm = BookmarkManager.INSTANCE
        val kind = str(data, "kind")
        if (kind == HOME || kind == WORK) {
            val lat = (data["lat"] as? JsonPrimitive)?.doubleOrNull ?: return null
            val lon = (data["lon"] as? JsonPrimitive)?.doubleOrNull ?: return null
            if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return null
            PlentyPlaces.set(context, kind, PlentyPlaces.Place(lat, lon, str(data, "name").orEmpty().take(300)))
            return kind
        }
        if (kind == "list") {
            val name = str(data, "name")?.trim()?.take(80)?.takeIf { it.isNotEmpty() } ?: return null
            if (PlentyMapsSync.isMirror(context, name)) return null
            if (bm.categories.none { it.name == name }) bm.createCategory(name)
            return PlentyMapsSync.listIdOf(name)
        }
        if (kind != null) return null
        val lat = (data["lat"] as? JsonPrimitive)?.doubleOrNull ?: return null
        val lon = (data["lon"] as? JsonPrimitive)?.doubleOrNull ?: return null
        if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return null
        val name = str(data, "name").orEmpty().take(300)
        val notes = str(data, "notes").orEmpty().take(5000)
        val color = (data["color"] as? JsonPrimitive)?.intOrNull ?: 0
        val catId = listFor(context, data) ?: return null
        val cat = bm.getCategoryById(catId) ?: return null
        val was = localId?.let { findPlace(context, it) }
        val keep = when {
            // the same place, changed on the other phone: changed here
            was != null && was.catId == catId && bm.getBookmarkInfo(was.bookmarkId)?.let { near(it.lat, lat) && near(it.lon, lon) } == true -> {
                bm.setBookmarkParams(was.bookmarkId, name, color, notes)
                was.bookmarkId
            }
            else -> {
                was?.let { bm.deleteBookmark(it.bookmarkId) }
                // already here (saved on both phones): that one
                val same = (0 until cat.bookmarksCount).map { bm.getBookmarkIdByPosition(cat.id, it) }.firstOrNull { id ->
                    bm.getBookmarkInfo(id)?.let { it.name == name && near(it.lat, lat) && near(it.lon, lon) } == true
                }
                if (same != null) {
                    bm.setBookmarkParams(same, name, color, notes)
                    same
                } else PlentyBookmarks.add(catId, lat, lon, name, color, notes) ?: return null
            }
        }
        val info = bm.getBookmarkInfo(keep) ?: return null
        return PlentyMapsSync.idOf(cat.name, info.lat, info.lon, info.name)
    }

    private fun writeTrack(context: Context, localId: String?, data: JsonObject): String? {
        val bm = BookmarkManager.INSTANCE
        val hash = ((data["file"] as? JsonObject)?.let { str(it, "hash") })?.takeIf { FileRef.HASH.matches(it) } ?: return null
        val id = "T$hash"
        val catId = listFor(context, data) ?: return null
        val name = str(data, "name").orEmpty().take(300)
        val color = (data["color"] as? JsonPrimitive)?.intOrNull ?: 0
        val description = str(data, "description").orEmpty().take(5000)
        val here = tracksHere(context)[id]
        if (here != null) {
            // renamed, recoloured or moved to another list on the other phone
            bm.setTrackParams(here.trackId, name, color, description)
            val now = bm.getTrack(here.trackId).categoryId
            if (now != catId) bm.changeTrackCategory(now, catId, here.trackId)
            removePending(context, id)
            return id
        }
        // its points come next, as a file ([saveFile]): until then it waits here as the other phone said
        putPending(context, id, data)
        return id
    }

    override fun delete(context: Context, collection: String, localId: String) {
        val bm = BookmarkManager.INSTANCE
        when {
            collection == PLACES && (localId == HOME || localId == WORK) -> PlentyPlaces.set(context, localId, null)
            collection == PLACES && localId.startsWith("L") -> {
                val cat = PlentyEngine.run(context) { ownLists(context).firstOrNull { PlentyMapsSync.listIdOf(it.name) == localId } } ?: return
                // a copy in the recycle bin first (made away from the main thread), then it goes
                if (cat.bookmarksCount + cat.tracksCount > 0) PlentyMapsShare.binQuietly(context, cat.id, cat.name, track = false)
                PlentyEngine.run(context) { bm.deleteCategory(cat.id) }
            }
            collection == PLACES -> PlentyEngine.run(context) {
                val spot = findPlace(context, localId) ?: return@run
                val info = bm.getBookmarkInfo(spot.bookmarkId)
                val cat = bm.getCategoryById(spot.catId)
                // only renamed on the other phone (a place is at the same spot in the same list): no recycle bin
                val renamed = info != null && cat != null && (0 until cat.bookmarksCount).map { bm.getBookmarkIdByPosition(cat.id, it) }
                    .any { it != spot.bookmarkId && bm.getBookmarkInfo(it)?.let { o -> near(o.lat, info.lat) && near(o.lon, info.lon) } == true }
                if (!renamed) PlentyMapsShare.binPlace(context, spot.bookmarkId)
                bm.deleteBookmark(spot.bookmarkId)
            }
            collection == TRACKS -> {
                if (removePending(context, localId)) return
                val here = PlentyEngine.run(context) { tracksHere(context)[localId]?.let { it.trackId to bm.getTrack(it.trackId).name } } ?: return
                PlentyMapsShare.binQuietly(context, here.first, here.second, track = true)
                PlentyEngine.run(context) { bm.deleteTrack(here.first) }
            }
        }
    }

    // ------------------------------------------------------------------ tracks' points

    override fun files(context: Context, collection: String, data: JsonObject): List<FileRef> {
        if (collection != TRACKS) return emptyList()
        val f = data["file"] as? JsonObject ?: return emptyList()
        val hash = str(f, "hash")?.takeIf { FileRef.HASH.matches(it) } ?: return emptyList()
        return listOf(FileRef(hash, (f["size"] as? JsonPrimitive)?.longOrNull ?: -1, POINTS_TYPE))
    }

    override fun openFile(context: Context, collection: String, ref: FileRef): java.io.InputStream? {
        if (collection != TRACKS) return null
        val points = PlentyEngine.run(context) {
            tracksHere(context)["T${ref.hash}"]?.let { PlentyBookmarks.trackPoints(it.trackId) }
        } ?: return null
        val bytes = pointsFile(points)
        return if (FileRef.hashOf(bytes.inputStream()) == ref.hash) bytes.inputStream() else null
    }

    override fun saveFile(context: Context, collection: String, ref: FileRef, file: File): Boolean {
        if (collection != TRACKS) return false
        if (file.length() > MAX_POINTS_FILE) return false
        val points = readPoints(file.readBytes()) ?: return false
        val id = "T${ref.hash}"
        val data = pending(context)[id] ?: return true // nothing waits for it (deleted meanwhile): nothing to do
        return PlentyEngine.run(context) {
            if (tracksHere(context).containsKey(id)) {
                removePending(context, id)
                return@run true
            }
            val catId = listFor(context, data) ?: return@run false
            val made = PlentyBookmarks.addTrack(catId, str(data, "name").orEmpty().take(300), (data["color"] as? JsonPrimitive)?.intOrNull ?: 0,
                str(data, "description").orEmpty().take(5000), points)
            if (made != null) removePending(context, id)
            made != null
        }
    }

    /** A points file: "plenty-track 1", then "lat,lon,altitude,time" a line, an empty line between a track's parts. */
    internal fun pointsFile(points: DoubleArray): ByteArray {
        val sb = StringBuilder(points.size * 12 + 32).append("plenty-track 1\n")
        var i = 0
        while (i + 3 < points.size) {
            if (points[i].isNaN()) sb.append('\n')
            else sb.append(String.format(Locale.ROOT, "%.7f,%.7f,%d,%d\n", points[i], points[i + 1], points[i + 2].toLong(), points[i + 3].toLong()))
            i += 4
        }
        return sb.toString().toByteArray()
    }

    /** The points in a points file, or null if it isn't one. */
    internal fun readPoints(bytes: ByteArray): DoubleArray? {
        val lines = String(bytes).split('\n')
        if (lines.firstOrNull() != "plenty-track 1") return null
        val out = ArrayList<Double>(lines.size * 4)
        for (line in lines.drop(1)) {
            if (line.isEmpty()) {
                if (out.isNotEmpty() && !out.last().isNaN()) repeat(4) { out.add(Double.NaN) }
                continue
            }
            val p = line.split(',')
            if (p.size != 4) return null
            val lat = p[0].toDoubleOrNull() ?: return null
            val lon = p[1].toDoubleOrNull() ?: return null
            if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return null
            out.add(lat)
            out.add(lon)
            out.add(p[2].toDoubleOrNull() ?: 0.0)
            out.add(p[3].toDoubleOrNull() ?: 0.0)
        }
        while (out.isNotEmpty() && out.last().isNaN()) repeat(4) { out.removeAt(out.size - 1) }
        return if (out.size >= 8) out.toDoubleArray() else null
    }

    /** A track's points are at most this big (a day of recording every second is about 3 MB). */
    private const val MAX_POINTS_FILE = 64L * 1024 * 1024

    // ------------------------------------------------------------------ tracks waiting for their points

    private fun pendingPrefs(c: Context) = c.applicationContext.getSharedPreferences(PENDING, Context.MODE_PRIVATE)

    private fun pending(c: Context): Map<String, JsonObject> = pendingPrefs(c).all.mapNotNull { (k, v) ->
        try {
            k to kotlinx.serialization.json.Json.parseToJsonElement(v as String) as JsonObject
        } catch (_: Exception) {
            null
        }
    }.toMap()

    private fun putPending(c: Context, id: String, data: JsonObject) = pendingPrefs(c).edit().putString(id, data.toString()).apply()

    private fun removePending(c: Context, id: String): Boolean {
        val p = pendingPrefs(c)
        if (!p.contains(id)) return false
        p.edit().remove(id).apply()
        return true
    }

    override fun synced(context: Context, changed: Int) {
        // the map and Saved redraw from the engine by themselves; Home and Work show on the next look at Saved
    }
}
