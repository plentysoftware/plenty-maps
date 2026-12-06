package org.plentysoftware.maps

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.preference.PreferenceManager
import app.organicmaps.R
import app.organicmaps.sdk.Framework
import org.plentysoftware.PlentyNet

/**
 * Your own map download server (Settings › Advanced › Map downloads, or Advanced on the first map download screen).
 * The map engine downloads from it itself, so the address is checked before it's kept: https anywhere, plain http
 * only to an address on your own network (a NAS at home, a Tailscale address), the same rule as every Plenty app.
 */
object PlentyMapServer {
    private val main = Handler(Looper.getMainLooper())

    /** Plain words for an address that isn't kept, or null when [url] may be used (empty: back to CoMaps' servers). */
    @JvmStatic
    fun problem(context: Context, url: String): String? {
        val u = url.trim()
        if (u.isEmpty()) return null
        if (!u.startsWith("http://", true) && !u.startsWith("https://", true)) return context.getString(R.string.download_resources_custom_url_error_scheme)
        if (!PlentyNet.safeToUse(u)) return context.getString(R.string.pm_server_not_home)
        return null
    }

    /**
     * Checks [url] away from the main thread (a name like "nas.lan" is looked up: every address it has must be on
     * your own network), then calls [done] on the main thread with null if it's fine or the problem in plain words.
     */
    @JvmStatic
    fun check(context: Context, url: String, done: (String?) -> Unit) {
        val app = context.applicationContext
        problem(app, url)?.let { return done(it) }
        val u = url.trim()
        if (u.isEmpty() || u.startsWith("https://", true)) return done(null)
        Thread {
            val ok = try {
                PlentyNet.safeToConnect(u)
            } catch (_: Exception) {
                false
            }
            main.post { done(if (ok) null else app.getString(R.string.pm_server_not_found)) }
        }.start()
    }

    /** Keeps [url] (already checked) and hands it to the map engine. */
    @JvmStatic
    fun save(context: Context, url: String): String {
        val normal = Framework.normalizeServerUrl(url.trim())
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(context.getString(R.string.pref_custom_map_download_url), normal).apply()
        try {
            Framework.applyCustomMapDownloadUrl(context, normal)
        } catch (_: Throwable) {
        }
        return normal
    }

    /**
     * At start: a plain http address to the internet kept by an older version (it took any http address) is
     * dropped, so maps never come over the internet unencrypted. Names that only work at home stay (they can't be
     * looked up while you're out).
     */
    fun tidy(context: Context) {
        try {
            val prefs = PreferenceManager.getDefaultSharedPreferences(context)
            val key = context.getString(R.string.pref_custom_map_download_url)
            val url = prefs.getString(key, "")?.trim().orEmpty()
            if (url.isNotEmpty() && !PlentyNet.safeToUse(url)) prefs.edit().putString(key, "").apply()
        } catch (_: Exception) {
        }
    }
}
