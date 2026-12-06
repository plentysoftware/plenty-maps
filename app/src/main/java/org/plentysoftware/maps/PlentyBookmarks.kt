package org.plentysoftware.maps

import androidx.annotation.Keep
import androidx.annotation.MainThread

/**
 * Adding a saved place without a place page open. CoMaps' own BookmarkManager.addNewBookmark only works on the place
 * page's selection: with none open it adds nothing, and with one open it would take that place's details. Plenty
 * adds places for lists shared with you, your own coming back, and the recycle bin, so it has its own call in the
 * engine (tools/plenty/apply_engine.py adds it at build time). Tracks the same: CoMaps can only make one by recording
 * or from a file, and Sync with your other phone sends a track's points and makes it again on the other phone.
 */
@Keep
object PlentyBookmarks {
    /**
     * Adds a place to the list [catId] at [lat], [lon], with its name, colour (BookmarkManager's colour number) and
     * notes. Main thread, with the engine up. Returns the new place's id, or null if the list isn't there.
     */
    @MainThread
    fun add(catId: Long, lat: Double, lon: Double, name: String, color: Int, notes: String): Long? {
        val id = nativeAddBookmark(catId, lat, lon, name, color, notes)
        return id.takeIf { it >= 0 }
    }

    /**
     * A track's points, for sending it to your other phone: four numbers each (latitude, longitude, height in metres,
     * time in seconds since 1970 or 0), with a row of NaNs between the parts of a track that has gaps. Main thread,
     * with the engine up. Null if the track isn't there.
     */
    @MainThread
    fun trackPoints(trackId: Long): DoubleArray? = nativeTrackPoints(trackId)

    /**
     * Adds a track to the list [catId] from [points] (as [trackPoints] gives them), with its name, colour (ARGB, as
     * Track.getColor gives it) and description. Main thread, with the engine up. Returns the new track's id, or null.
     */
    @MainThread
    fun addTrack(catId: Long, name: String, color: Int, description: String, points: DoubleArray): Long? {
        val id = nativeAddTrack(catId, name, color, description, points)
        return id.takeIf { it >= 0 }
    }

    @JvmStatic
    @Keep
    private external fun nativeTrackPoints(trackId: Long): DoubleArray?

    @JvmStatic
    @Keep
    private external fun nativeAddTrack(catId: Long, name: String, color: Int, descr: String, points: DoubleArray): Long

    @JvmStatic
    @Keep
    private external fun nativeAddBookmark(catId: Long, lat: Double, lon: Double, name: String, color: Int, descr: String): Long
}
