package org.polyfrost.polyplus.client.features

object PauseOnUnfocusLogic {
    @JvmStatic
    fun shouldPauseOnUnfocus(
        pauseOnUnfocus: Boolean,
        pauseOnUnfocusInSingleplayer: Boolean,
        isSingleplayer: Boolean,
    ): Boolean = pauseOnUnfocus || (pauseOnUnfocusInSingleplayer && isSingleplayer)
}
