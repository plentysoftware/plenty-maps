package org.plentysoftware.maps

import android.content.Context
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import android.util.Log
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.Router
import app.organicmaps.sdk.routing.RoutingOptions
import app.organicmaps.sdk.settings.RoadType
import app.organicmaps.sdk.util.Config
import app.organicmaps.sdk.util.NetworkPolicy
import app.organicmaps.sdk.util.PowerManagment
import app.organicmaps.util.ThemeSwitcher

/**
 * The map engine's own settings (the dark map, 3D, roads to avoid, mobile data and the like), as a settings file:
 * "plenty_maps_engine". The engine keeps these in its own native file, which Settings files, Export everything,
 * Move your data and Sync with your other phone can't see, so [store] shows them as a settings file would look.
 *
 * Reading and writing need the map engine. Plenty's own screens start it; background sync never does, so a value
 * that comes in while it's down waits in [WAITING] and is put to use as soon as the engine is up
 * ([applyWaiting], from MwmApplication). Things that are about this phone aren't here: where maps are saved, the
 * map's text size (it needs the map showing), the voice (it depends on the phone's voices).
 *
 * Search history and Google location are privacy settings: a file can only ever turn them off.
 */
object PlentyEngineSettings {
    /** The settings file's name (the key in settings files and Move files). */
    const val FILE = "plenty_maps_engine"

    /** Values that came in while the engine was down, until it is up. Not a settings file. */
    private const val WAITING = "plenty_maps_engine_waiting"

    const val MAP_THEME = "map_theme"
    const val MOBILE_DATA = "mobile_data"
    const val SEARCH_HISTORY = "search_history"
    const val GOOGLE_LOCATION = "google_location"

    private val themes = setOf(Config.UiTheme.DEFAULT, Config.UiTheme.NIGHT, Config.UiTheme.AUTO, Config.UiTheme.NAV_AUTO)
    private val mobileData = setOf(NetworkPolicy.Type.ASK.name, NetworkPolicy.Type.ALWAYS.name, NetworkPolicy.Type.NEVER.name)

    private fun flag(key: String, default: Boolean, read: () -> Boolean, write: (Boolean) -> Unit) =
        EngineSetting(key, default, { it is Boolean }, { read() }, { write(it as Boolean) })

    private fun choice(key: String, default: Int, allowed: Set<Int>, read: () -> Int, write: (Int) -> Unit) =
        EngineSetting(key, default, { it is Int && it in allowed }, { read() }, { write(it as Int) })

    private fun text(key: String, default: String, allowed: Set<String>, read: () -> String, write: (String) -> Unit) =
        EngineSetting(key, default, { it is String && it in allowed }, { read() }, { write(it as String) })

    private fun mode(): Framework.Params3dMode {
        val m = Framework.Params3dMode()
        Framework.nativeGet3dMode(m)
        return m
    }

    /** Roads to avoid, as the Roads to avoid page shows them. */
    private val avoid = listOf(
        Router.Vehicle to listOf(RoadType.Toll, RoadType.Motorway, RoadType.Ferry, RoadType.Dirty, RoadType.Paved),
        Router.Bicycle to listOf(RoadType.Ferry, RoadType.Dirty, RoadType.Steps, RoadType.Paved),
        Router.Pedestrian to listOf(RoadType.Ferry, RoadType.Dirty, RoadType.Steps, RoadType.Paved),
    )

    /** Every engine setting a settings file carries, each with its default (which says its kind). */
    val settings: List<EngineSetting> by lazy {
        val list = mutableListOf(
            flag("zoom_buttons", true, { Config.showZoomButtons() }, { Config.setShowZoomButtons(it) }),
            flag("keep_screen_on", false, { Config.isKeepScreenOnEnabled() }, { Config.setKeepScreenOnEnabled(it) }),
            flag("show_on_lock_screen", false, { Config.isShowOnLockScreenEnabled() }, { Config.setShowOnLockScreenEnabled(it) }),
            flag("auto_download_maps", true, { Config.isAutodownloadEnabled() }, { Config.setAutodownloadEnabled(it) }),
            flag("map_3d", true, { mode().enabled }, { on -> Framework.nativeSet3dMode(on, mode().buildings) }),
            flag("map_3d_buildings", true, { mode().buildings }, { on -> Framework.nativeSet3dMode(mode().enabled, on) }),
            flag("auto_zoom", true, { Framework.nativeGetAutoZoomEnabled() }, { Framework.nativeSetAutoZoomEnabled(it) }),
            flag("bookmark_labels", true, { Framework.nativeGetShowBookmarkLabels() }, { Framework.nativeSetShowBookmarkLabels(it) }),
            flag("transliteration", false, { Config.isTransliteration() }, { Config.setTransliteration(it) }),
            // 0 only the first language, 1 the phone's order, 2 the local one (the Map look page's three choices)
            choice("map_language_handling", 2, setOf(0, 1, 2), { Config.getAlternativeMapLanguageHandling() }, { Config.setAlternativeMapLanguageHandling(it) }),
            // the Battery page's choices: normal, save a lot, automatic
            choice("power_saving", PowerManagment.AUTO, setOf(PowerManagment.NORMAL, PowerManagment.HIGH, PowerManagment.AUTO),
                { PowerManagment.getScheme() }, { PowerManagment.setScheme(it) }),
            text(MAP_THEME, Config.UiTheme.AUTO, themes, { Config.UiTheme.getUiThemeSettings() }, { v ->
                if (Config.UiTheme.setUiThemeSettings(v)) ThemeSwitcher.INSTANCE.restart(false)
            }),
            text(MOBILE_DATA, NetworkPolicy.Type.ASK.name, mobileData, {
                val t = Config.getUseMobileDataSettings()
                if (t == NetworkPolicy.Type.NOT_TODAY || t == NetworkPolicy.Type.TODAY) NetworkPolicy.Type.ASK.name else t.name
            }, { Config.setUseMobileDataSettings(NetworkPolicy.Type.valueOf(it)) }),
            // privacy: a file only ever turns these off (see PlentyMaps.settingsFiles)
            flag(SEARCH_HISTORY, true, { Config.isSearchHistoryEnabled() }, { on ->
                Config.setSearchHistoryEnabled(on)
                if (!on) try {
                    app.organicmaps.sdk.search.SearchRecents.clear()
                } catch (_: Throwable) {
                }
            }),
            // turning it on needs the phone's permission and Google's services: only the Privacy page does that
            EngineSetting(GOOGLE_LOCATION, false, { it == false }, { Config.useGoogleServices() }, { Config.setUseGoogleService(false) }),
        )
        for ((router, roads) in avoid) {
            for (road in roads) {
                list += flag(avoidKey(road, router), false, { RoutingOptions.hasOption(road, router) }, { on ->
                    if (on) {
                        // avoiding unpaved and avoiding paved roads can't both be on
                        if (road == RoadType.Dirty) RoutingOptions.removeOption(RoadType.Paved, router)
                        if (road == RoadType.Paved) RoutingOptions.removeOption(RoadType.Dirty, router)
                        RoutingOptions.addOption(road, router)
                    } else {
                        RoutingOptions.removeOption(road, router)
                    }
                })
            }
        }
        list
    }

    private fun avoidKey(road: RoadType, router: Router) = "avoid_${road.name.lowercase()}_${router.name.lowercase()}"

    /** Each setting with its default, for [org.plentysoftware.settings.PlentySettingsFile.addFile]. */
    fun defaults(): Map<String, Any> = settings.associate { it.key to it.default }

    /** The settings file as the shared settings code opens it. */
    @JvmStatic
    fun store(context: Context): SharedPreferences {
        val app = context.applicationContext
        return EngineSettingsStore(settings, PrefsWaiting(app.getSharedPreferences(WAITING, Context.MODE_PRIVATE)), object : EngineAccess {
            override fun <T> run(block: () -> T): T? = PlentyEngine.ifUp(app, block)
        })
    }

    /** Puts what waited for the engine to use, once it is up. Called as the engine finishes starting. */
    @JvmStatic
    fun applyWaiting(context: Context) {
        val app = context.applicationContext
        // the engine tells us it's up on whichever thread it likes: the engine's calls belong on the main one
        Handler(Looper.getMainLooper()).post {
            try {
                (store(app) as EngineSettingsStore).applyWaiting()
            } catch (e: Throwable) {
                Log.w("PlentyEngineSettings", "Couldn't apply the waiting settings", e)
            }
        }
    }

    private class PrefsWaiting(private val prefs: SharedPreferences) : Waiting {
        override fun all(): Map<String, Any> = prefs.all.filterValues { it is Boolean || it is Int || it is String }.mapValues { it.value!! }

        override fun put(key: String, value: Any) {
            val e = prefs.edit()
            when (value) {
                is Boolean -> e.putBoolean(key, value)
                is Int -> e.putInt(key, value)
                is String -> e.putString(key, value)
            }
            e.apply()
        }

        override fun remove(key: String) {
            prefs.edit().remove(key).apply()
        }
    }
}

/** One engine setting: its name in settings files, its default (the default's type is its kind), and how to read and set it. */
class EngineSetting(
    val key: String,
    val default: Any,
    /** Whether a value is one this setting can take (right kind, in range). */
    val accepts: (Any) -> Boolean,
    val read: () -> Any,
    val write: (Any) -> Unit,
)

/** Where values wait while the engine is down. */
interface Waiting {
    fun all(): Map<String, Any>
    fun put(key: String, value: Any)
    fun remove(key: String)
}

/** The way to the engine: runs the block with it up, or returns null if it isn't. */
interface EngineAccess {
    fun <T> run(block: () -> T): T?
}

/**
 * The engine's settings as an Android settings file, for the shared settings code (settings files, Export
 * everything, Move your data, phone sync, Reset all settings).
 *
 * - [getAll]: what the engine holds now, or what is waiting for it while it isn't up.
 * - a change goes to the engine; if the engine isn't up it waits, and [applyWaiting] puts it to use later.
 * - removing a setting (Reset all settings) sets it to its default; clear() sets them all to their defaults.
 * - a value of the wrong kind or out of range is dropped, whatever a file says.
 */
class EngineSettingsStore(
    private val settings: List<EngineSetting>,
    private val waiting: Waiting,
    private val engine: EngineAccess,
) : SharedPreferences {
    private val byKey = settings.associateBy { it.key }

    override fun getAll(): MutableMap<String, *> {
        val out = HashMap<String, Any>(waiting.all().filterKeys { it in byKey })
        val live = engine.run {
            settings.mapNotNull { s ->
                try {
                    s.key to s.read()
                } catch (_: Throwable) {
                    null
                }
            }.toMap()
        }
        if (live != null) out.putAll(live)
        return out
    }

    private fun value(key: String?): Any? = if (key == null) null else getAll()[key]

    override fun getString(key: String?, defValue: String?): String? = value(key) as? String ?: defValue

    override fun getStringSet(key: String?, defValues: MutableSet<String>?): MutableSet<String>? = defValues

    override fun getInt(key: String?, defValue: Int): Int = (value(key) as? Int) ?: defValue

    override fun getLong(key: String?, defValue: Long): Long = (value(key) as? Number)?.toLong() ?: defValue

    override fun getFloat(key: String?, defValue: Float): Float = (value(key) as? Number)?.toFloat() ?: defValue

    override fun getBoolean(key: String?, defValue: Boolean): Boolean = (value(key) as? Boolean) ?: defValue

    override fun contains(key: String?): Boolean = key != null && getAll().containsKey(key)

    override fun registerOnSharedPreferenceChangeListener(listener: SharedPreferences.OnSharedPreferenceChangeListener?) {}

    override fun unregisterOnSharedPreferenceChangeListener(listener: SharedPreferences.OnSharedPreferenceChangeListener?) {}

    override fun edit(): SharedPreferences.Editor = EngineEditor()

    /** The value as this setting takes it (a whole number for an Int, and so on), or null if it can't. */
    private fun coerce(setting: EngineSetting, value: Any?): Any? {
        val kind: Any? = when (setting.default) {
            is Boolean -> value as? Boolean
            is Int -> (value as? Number)?.takeIf { it.toDouble() == Math.rint(it.toDouble()) }?.toInt()
            is String -> value as? String
            else -> null
        }
        return kind?.takeIf { setting.accepts(it) }
    }

    /** Sets these in the engine, or makes them wait if it isn't up. */
    private fun change(changes: Map<EngineSetting, Any>) {
        if (changes.isEmpty()) return
        val failed = engine.run {
            val bad = ArrayList<EngineSetting>()
            for ((s, v) in changes) {
                try {
                    s.write(v)
                    waiting.remove(s.key)
                } catch (e: Throwable) {
                    warn("Couldn't set ${s.key}", e)
                    bad += s
                }
            }
            bad
        }
        // the engine isn't up: all wait; or it didn't take some: those wait
        (failed ?: changes.keys.toList()).forEach { s -> waiting.put(s.key, changes.getValue(s)) }
    }

    /** Puts what waited for the engine to use. */
    fun applyWaiting() {
        val waits = waiting.all()
        if (waits.isEmpty()) return
        val changes = LinkedHashMap<EngineSetting, Any>()
        for ((k, v) in waits) {
            val s = byKey[k]
            val ok = s?.let { coerce(it, v) }
            if (s == null || ok == null) waiting.remove(k) else changes[s] = ok
        }
        change(changes)
    }

    private inner class EngineEditor : SharedPreferences.Editor {
        private val puts = LinkedHashMap<String, Any?>()
        private val removes = LinkedHashSet<String>()
        private var clearAll = false

        private fun put(key: String?, value: Any?): SharedPreferences.Editor {
            if (key != null) {
                puts[key] = value
                removes.remove(key)
            }
            return this
        }

        override fun putString(key: String?, value: String?) = put(key, value)

        override fun putStringSet(key: String?, values: MutableSet<String>?) = this

        override fun putInt(key: String?, value: Int) = put(key, value)

        override fun putLong(key: String?, value: Long) = put(key, value)

        override fun putFloat(key: String?, value: Float) = put(key, value)

        override fun putBoolean(key: String?, value: Boolean) = put(key, value)

        override fun remove(key: String?): SharedPreferences.Editor {
            if (key != null) {
                removes += key
                puts.remove(key)
            }
            return this
        }

        override fun clear(): SharedPreferences.Editor {
            clearAll = true
            return this
        }

        override fun commit(): Boolean {
            flush()
            return true
        }

        override fun apply() = flush()

        private fun flush() {
            val changes = LinkedHashMap<EngineSetting, Any>()
            if (clearAll) settings.forEach { changes[it] = it.default }
            removes.forEach { k -> byKey[k]?.let { changes[it] = it.default } }
            for ((k, v) in puts) {
                val s = byKey[k] ?: continue
                val ok = coerce(s, v) ?: continue
                changes[s] = ok
            }
            change(changes)
        }
    }

    private fun warn(message: String, e: Throwable) {
        try {
            Log.w("PlentyEngineSettings", message, e)
        } catch (_: Throwable) {
            // not on a phone (a unit test): nothing to log to
        }
    }
}
