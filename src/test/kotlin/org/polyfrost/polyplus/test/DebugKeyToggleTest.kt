package org.polyfrost.polyplus.test

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.polyfrost.polyplus.client.features.DebugKeyToggle

class DebugKeyToggleTest {
    private val keyF3 = 61
    private val keyF4 = 62
    private val keyB = 48
    private val keyH = 35
    private val keyW = 17
    private val keyLShift = 42

    @BeforeEach
    fun resetState() {
        DebugKeyToggle.reset()
    }

    @Test
    fun `plain F3 tap toggles only on release`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        // Repeated key-down while holding does not trigger or reset
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertTrue(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
        // Subsequent release without press does nothing
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
    }

    @Test
    fun `F3 combo suppresses debug toggle on release`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyB, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyB, false))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))

        // Next plain F3 tap works cleanly
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertTrue(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
    }

    @Test
    fun `movement or modifier keys during F3 hold do not cancel F3 toggle`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyW, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyLShift, true))
        assertTrue(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
    }

    @Test
    fun `disabled feature or open screen never toggles and clears held state`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, true, keyF3, keyH, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))

        assertFalse(DebugKeyToggle.onKeyEvent(false, false, keyF3, keyF3, true))
        assertFalse(DebugKeyToggle.onKeyEvent(false, false, keyF3, keyF3, false))
    }

    @Test
    fun `Keyyyyyyyy-style repeated F3 keydown events never spam toggle or clear combo state`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        // Simulate holding F3 while a key-repeat mod emits repeated non-repeat keydown events
        repeat(10) {
            assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        }
        // Pressing F4 (or B) mid-hold marks combo used; further F3 repeats must not reset it
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF4, true))
        repeat(5) {
            assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        }
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
    }

    @Test
    fun `resetting on open screen keeps next plain F3 tap working after F3+F4`() {
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF4, true))
        // Screen opens and consumes the F3 release event; tick() resets DebugKeyToggle
        DebugKeyToggle.reset()
        // Next plain F3 tap toggles cleanly on the very first try
        assertFalse(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, true))
        assertTrue(DebugKeyToggle.onKeyEvent(true, false, keyF3, keyF3, false))
    }
}
