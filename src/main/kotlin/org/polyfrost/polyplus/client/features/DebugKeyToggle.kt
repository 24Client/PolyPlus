package org.polyfrost.polyplus.client.features

object DebugKeyToggle {
    // LWJGL 2 key codes for 1.8.9 vanilla and common modded F3 debug combinations.
    // Deliberately excludes movement/modifier keys (W, Space, Shift, Alt, Ctrl) so tapping F3 while moving still works.
    private val COMBO_KEYS = setOf(
        16, // Q (help)
        20, // T (reload resources)
        23, // I (copy data)
        25, // P (pause on lost focus)
        30, // A (reload chunks)
        31, // S (reload resources)
        32, // D (clear chat)
        33, // F (render distance)
        34, // G (chunk borders)
        35, // H (advanced tooltips)
        46, // C (debug crash / copy coords)
        48, // B (hitboxes)
        49, // N (creative/spectator)
        62, // F4 (disable shader / gamemode switcher)
    )

    private var f3Held = false
    private var f3ComboUsed = false

    @JvmStatic
    fun reset() {
        f3Held = false
        f3ComboUsed = false
    }

    @JvmStatic
    fun isDebugComboKey(key: Int): Boolean = key in COMBO_KEYS

    /**
     * Processes a single keyboard event inside 1.8.9's `Minecraft.tick()` loop.
     * Returns `true` when the F3 debug overlay should toggle (on key release without a debug combo).
     */
    @JvmStatic
    fun onKeyEvent(
        enabled: Boolean,
        screenOpen: Boolean,
        debugKey: Int,
        key: Int,
        pressed: Boolean,
    ): Boolean {
        if (!enabled || screenOpen) {
            reset()
            return false
        }
        if (pressed) {
            if (key == debugKey) {
                if (!f3Held) {
                    f3Held = true
                    f3ComboUsed = false
                }
            } else if (f3Held && isDebugComboKey(key)) {
                f3ComboUsed = true
            }
            return false
        }
        if (key == debugKey && f3Held) {
            val shouldToggle = !f3ComboUsed
            reset()
            return shouldToggle
        }
        return false
    }
}
