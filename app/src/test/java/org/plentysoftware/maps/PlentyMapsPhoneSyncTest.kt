package org.plentysoftware.maps

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** A track's points file, as Sync with your other phone sends it: the same points come back, and nothing odd gets in. */
class PlentyMapsPhoneSyncTest {
    private val nan = Double.NaN

    @Test
    fun pointsComeBackTheSame() {
        val points = doubleArrayOf(
            -19.2590123, 146.8169456, 12.0, 1_765_000_000.0,
            -19.2591, 146.817, 13.0, 1_765_000_005.0,
            nan, nan, nan, nan,
            -19.26, 146.82, 0.0, 0.0,
            -19.261, 146.821, 0.0, 0.0,
        )
        val file = PlentyMapsPhoneSync.pointsFile(points)
        assertTrue(String(file).startsWith("plenty-track 1\n"))
        val back = PlentyMapsPhoneSync.readPoints(file)!!
        assertEquals(points.size, back.size)
        for (i in points.indices) {
            if (points[i].isNaN()) assertTrue(back[i].isNaN()) else assertEquals(points[i], back[i], 1e-7)
        }
    }

    @Test
    fun theSameTrackMakesTheSameFile() {
        val points = doubleArrayOf(1.0, 2.0, 3.0, 4.0, 1.5, 2.5, 3.0, 5.0)
        assertArrayEquals(PlentyMapsPhoneSync.pointsFile(points), PlentyMapsPhoneSync.pointsFile(points.copyOf()))
    }

    @Test
    fun junkIsRefused() {
        assertNull(PlentyMapsPhoneSync.readPoints("not a track".toByteArray()))
        assertNull(PlentyMapsPhoneSync.readPoints("plenty-track 1\n1,2,3\n".toByteArray()))
        // off the globe
        assertNull(PlentyMapsPhoneSync.readPoints("plenty-track 1\n95,2,0,0\n1,2,0,0\n".toByteArray()))
        // one point isn't a track
        assertNull(PlentyMapsPhoneSync.readPoints("plenty-track 1\n1,2,0,0\n".toByteArray()))
    }

    @Test
    fun gapsAtTheEndsAreDropped() {
        val back = PlentyMapsPhoneSync.readPoints("plenty-track 1\n\n1,2,0,0\n1.1,2.1,0,0\n\n\n".toByteArray())!!
        assertEquals(8, back.size)
        assertTrue(back.none { it.isNaN() })
    }
}
