package org.polyfrost.polyplus.test

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.polyplus.client.features.PauseOnUnfocusLogic

class PauseOnUnfocusLogicTest {
    @Test
    fun globalToggleEnabledAlwaysPauses() {
        assertEquals(true, PauseOnUnfocusLogic.shouldPauseOnUnfocus(true, false, false))
        assertEquals(true, PauseOnUnfocusLogic.shouldPauseOnUnfocus(true, false, true))
        assertEquals(true, PauseOnUnfocusLogic.shouldPauseOnUnfocus(true, true, false))
        assertEquals(true, PauseOnUnfocusLogic.shouldPauseOnUnfocus(true, true, true))
    }

    @Test
    fun globalToggleDisabledRespectsSingleplayerToggle() {
        assertEquals(false, PauseOnUnfocusLogic.shouldPauseOnUnfocus(false, false, false))
        assertEquals(false, PauseOnUnfocusLogic.shouldPauseOnUnfocus(false, false, true))
        assertEquals(false, PauseOnUnfocusLogic.shouldPauseOnUnfocus(false, true, false))
        assertEquals(true, PauseOnUnfocusLogic.shouldPauseOnUnfocus(false, true, true))
    }
}
