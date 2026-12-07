package org.plentysoftware.maps

import app.organicmaps.sdk.util.Config
import android.app.Application
import android.content.Intent
import androidx.preference.PreferenceManager
import app.organicmaps.R
import app.organicmaps.sdk.R as SdkR
import org.plentysoftware.settings.PlentyPermissions
import org.plentysoftware.settings.PlentySettingsFile
import org.plentysoftware.settings.PlentySettingsRules
import org.plentysoftware.sync.PlentySync
import org.plentysoftware.welcome.PlentyWelcome

/** Plenty's side of Plenty Maps, set up as the app starts (from MwmApplication). */
object PlentyMaps {
    const val PRIVACY_URL = "https://github.com/plentysoftware/plenty-maps/blob/main/PRIVACY.md"

    /** Plenty Maps' own settings (updating maps by themselves). */
    const val PREFS = "plenty_maps"

    /** The map's settings kept by CoMaps' screens in Android's usual settings file, as Plenty knows them. */
    const val MAP_SETTINGS = "plenty_maps_map"

    fun setUp(app: Application) {
        // An old version's own map server over plain http to the internet: dropped before the map engine reads it
        PlentyMapServer.tidy(app)
        settingsFiles(app)
        PlentyPermissions.why = mapOf(
            PlentyPermissions.LOCATION to app.getString(R.string.pm_perm_location_why),
            PlentyPermissions.NOTIFICATIONS to app.getString(R.string.pm_perm_notifications_why),
        )
        // Move your data (all your lists, password-protected if you like) and the recycle bin
        org.plentysoftware.share.PlentyData.app = PlentyMapsShare.Data
        PlentyMapsShare.setUpBin()
        PlentyWelcome.privacyNote = app.getString(R.string.plenty_welcome_maps_title) to app.getString(R.string.plenty_welcome_maps)
        PlentyWelcome.privacyUrl = PRIVACY_URL
        // the welcome's last step joins Plenty Connect (or says Welcome back, if another Plenty app is joined)
        PlentyWelcome.offerJoin = true
        PlentyWelcome.connectKinds = listOf(PlentyMapsSync.PLACES to app.getString(R.string.pm_sync_places))
        // background sync at the phone's interval (the same for every Plenty app), soon after changes
        org.plentysoftware.connect.ConnectSync.register(app) { c, force, done -> PlentyMapsSync.maybeSync(c, force, done) }
        org.plentysoftware.connect.Connect.onLeft = { c -> PlentyMapsSync.forget(c) }
        // Other ways to sync: your lists, places, tracks, Home and Work with your other phone or through a folder
        PlentySync.register(app, PlentyMapsPhoneSync)
        PlentyWelcome.restore = PlentyWelcome.Restore(
            title = app.getString(R.string.plenty_welcome_restore_title),
            body = app.getString(R.string.plenty_welcome_restore_body),
            fresh = app.getString(R.string.plenty_welcome_restore_fresh),
            restore = app.getString(R.string.plenty_welcome_restore_yes),
        ) { activity -> activity.startActivity(Intent(activity, PlentyRestoreActivity::class.java)) }
        // The map goes dark with the phone, like the rest of the Plenty apps (once; after that it's your choice)
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            try {
                val p = app.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE)
                if (!p.getBoolean(DARK_FOLLOWS, false)) {
                    p.edit().putBoolean(DARK_FOLLOWS, true).apply()
                    if (Config.UiTheme.getUiThemeSettings() == Config.UiTheme.DEFAULT)
                        Config.UiTheme.setUiThemeSettings(Config.UiTheme.AUTO)
                }
            } catch (_: Throwable) {
            }
        }
    }

    /** Done once on this phone: the map follows the phone's dark theme (this phone's own, never in a settings file). */
    private const val DARK_FOLLOWS = "was_dark_follows_phone"

    /**
     * Every settings file of Plenty Maps' own, with each setting you can change and its default, so settings files,
     * Export everything, Move your data and a new phone get them all. The map engine keeps its own settings (the dark
     * map, 3D, roads to avoid, mobile data and the like) in its own file: [PlentyEngineSettings] shows them as one more
     * settings file here. Not in any: where maps are saved (this phone's), the map's text size (it needs the map
     * showing) and the voice (it depends on the phone's voices).
     */
    private fun settingsFiles(app: Application) {
        val old = app.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE)
        // before 0.20.0 the done-once note had a name that looked like a setting
        if (old.contains("dark_follows_phone")) old.edit().putBoolean(DARK_FOLLOWS, old.getBoolean("dark_follows_phone", false)).remove("dark_follows_phone").apply()
        PlentySettingsFile.addFile(PREFS, defaults = mapOf(PlentyMapUpdates.KEY to PlentyMapUpdates.OFF))
        // where each list is kept and who it's shared with
        PlentySettingsFile.addFile(PlentyMapsSync.LISTS_FILE, defaults = mapOf(PlentyMapsSync.SHARES_KEY to "{}", PlentyMapsSync.LOCAL_KEY to emptySet<String>()))
        // the settings CoMaps' code keeps in Android's usual file (Navigation, Voice directions, Map buttons)
        val s = { id: Int -> app.getString(id) }
        PlentySettingsFile.addFile(MAP_SETTINGS, defaults = mapOf(
            app.getString(SdkR.string.pref_enable_auto_reroute) to true,
            s(R.string.pref_speedlimit) to true,
            s(R.string.pref_tts_street_names) to false,
            s(R.string.pref_tts_speed_cameras) to s(R.string.auto_enum_value),
            s(R.string.pref_long_tap_fullscreen) to false,
        )) { PreferenceManager.getDefaultSharedPreferences(it) }
        // this phone's backup folder (CoMaps' own backups) is this phone's own: never in a settings file, Move or phone
        // sync, and never taken from one
        PlentySettingsFile.phoneOnly(MAP_SETTINGS, "backup_location")
        // the map engine's own settings; search history and Google location are privacy: a file only ever turns them off
        PlentySettingsFile.addFile(PlentyEngineSettings.FILE, defaults = PlentyEngineSettings.defaults()) { PlentyEngineSettings.store(it) }
        PlentySettingsFile.protect(PlentyEngineSettings.FILE, PlentyEngineSettings.SEARCH_HISTORY, safeValue = false)
        PlentySettingsFile.protect(PlentyEngineSettings.FILE, PlentyEngineSettings.GOOGLE_LOCATION, safeValue = false)
        val cameras = setOf(s(R.string.auto_enum_value), s(R.string.always_enum_value), s(R.string.never_enum_value))
        PlentySettingsRules.appTextRules = PlentySettingsRules.appTextRules + mapOf(
            PlentyMapUpdates.KEY to { v: String -> v in setOf(PlentyMapUpdates.OFF, PlentyMapUpdates.WIFI, PlentyMapUpdates.WIFI_CHARGING) },
            PlentyMapsSync.SHARES_KEY to { v: String -> PlentyMapsSync.validShares(v) },
            s(R.string.pref_tts_speed_cameras) to { v: String -> v in cameras },
            PlentyEngineSettings.MAP_THEME to { v: String -> v in setOf(Config.UiTheme.DEFAULT, Config.UiTheme.NIGHT, Config.UiTheme.AUTO, Config.UiTheme.NAV_AUTO) },
            PlentyEngineSettings.MOBILE_DATA to { v: String -> v in setOf("ASK", "ALWAYS", "NEVER") },
        )
    }
}
