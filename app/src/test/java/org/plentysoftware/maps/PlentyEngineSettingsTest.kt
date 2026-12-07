package org.plentysoftware.maps

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The map engine's settings as a settings file: values go to the engine, wait while it's down, and only good ones get in. */
class PlentyEngineSettingsTest {
    private class Waits : Waiting {
        val map = LinkedHashMap<String, Any>()
        override fun all(): Map<String, Any> = map.toMap()
        override fun put(key: String, value: Any) {
            map[key] = value
        }

        override fun remove(key: String) {
            map.remove(key)
        }
    }

    private class Engine(var up: Boolean) : EngineAccess {
        override fun <T> run(block: () -> T): T? = if (up) block() else null
    }

    /** A made-up engine: a switch, a number from 0 to 2 and a theme. */
    private class Fake {
        var wide = true
        var level = 2
        var theme = "AUTO"
        var broken = false
        val settings = listOf(
            EngineSetting("wide", true, { it is Boolean }, { wide }, {
                if (broken) error("the engine said no")
                wide = it as Boolean
            }),
            EngineSetting("level", 2, { it is Int && it in 0..2 }, { level }, { level = it as Int }),
            EngineSetting("theme", "AUTO", { it == "AUTO" || it == "NIGHT" }, { theme }, { theme = it as String }),
        )
    }

    private fun store(f: Fake, waits: Waits, engine: Engine) = EngineSettingsStore(f.settings, waits, engine)

    @Test
    fun readsWhatTheEngineHolds() {
        val f = Fake().apply { wide = false; level = 1; theme = "NIGHT" }
        val s = store(f, Waits(), Engine(true))
        assertEquals(mapOf("wide" to false, "level" to 1, "theme" to "NIGHT"), s.all)
        assertFalse(s.getBoolean("wide", true))
        assertEquals(1, s.getInt("level", 9))
        assertEquals("NIGHT", s.getString("theme", null))
        assertTrue(s.contains("level"))
        assertFalse(s.contains("nothing"))
    }

    @Test
    fun changesGoToTheEngine() {
        val f = Fake()
        val waits = Waits()
        store(f, waits, Engine(true)).edit().putBoolean("wide", false).putInt("level", 0).putString("theme", "NIGHT").apply()
        assertFalse(f.wide)
        assertEquals(0, f.level)
        assertEquals("NIGHT", f.theme)
        assertTrue(waits.map.isEmpty())
    }

    @Test
    fun whileTheEngineIsDownChangesWaitAndAreReadBack() {
        val f = Fake()
        val waits = Waits()
        val engine = Engine(false)
        val s = store(f, waits, engine)
        s.edit().putBoolean("wide", false).putInt("level", 1).apply()
        assertTrue(f.wide)
        assertEquals(mapOf("wide" to false, "level" to 1), s.all)

        engine.up = true
        s.applyWaiting()
        assertFalse(f.wide)
        assertEquals(1, f.level)
        assertTrue(waits.map.isEmpty())
    }

    @Test
    fun badValuesAreDropped() {
        val f = Fake()
        val waits = Waits()
        store(f, waits, Engine(true)).edit()
            .putString("wide", "yes") // the wrong kind
            .putInt("level", 7) // out of range
            .putString("theme", "PURPLE") // not a theme
            .putBoolean("unknown", true) // not an engine setting
            .apply()
        assertTrue(f.wide)
        assertEquals(2, f.level)
        assertEquals("AUTO", f.theme)
        assertTrue(waits.map.isEmpty())
    }

    @Test
    fun aWholeNumberFromAFileIsAnInt() {
        val f = Fake()
        store(f, Waits(), Engine(true)).edit().putFloat("level", 1.0f).putLong("level", 0L).apply()
        assertEquals(0, f.level)
    }

    @Test
    fun removingASettingPutsBackItsDefault() {
        val f = Fake().apply { wide = false; level = 0; theme = "NIGHT" }
        store(f, Waits(), Engine(true)).edit().remove("wide").remove("theme").apply()
        assertTrue(f.wide)
        assertEquals("AUTO", f.theme)
        assertEquals(0, f.level)
    }

    @Test
    fun clearPutsBackEveryDefault() {
        val f = Fake().apply { wide = false; level = 0; theme = "NIGHT" }
        store(f, Waits(), Engine(true)).edit().clear().commit()
        assertTrue(f.wide)
        assertEquals(2, f.level)
        assertEquals("AUTO", f.theme)
    }

    @Test
    fun aSettingTheEngineWontTakeWaitsAndTheRestStillGo() {
        val f = Fake().apply { broken = true }
        val waits = Waits()
        store(f, waits, Engine(true)).edit().putBoolean("wide", false).putInt("level", 0).apply()
        assertEquals(0, f.level)
        assertEquals(mapOf<String, Any>("wide" to false), waits.map)
    }

    @Test
    fun waitingValuesThatAreNoLongerGoodAreForgotten() {
        val f = Fake()
        val waits = Waits().apply { put("level", 9); put("old_setting", true) }
        store(f, waits, Engine(true)).applyWaiting()
        assertEquals(2, f.level)
        assertTrue(waits.map.isEmpty())
    }
}
