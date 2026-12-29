Goal: Add pause menu animation customization (and simple easy-win OneClient screen animation controls) to PolyPlus (OneClient) for Minecraft 1.8.9 (Ornithe).

Requirements:
1. Locate where the OneClient Pause Menu screen defines its open/close/fade/slide/blur/camera animation timings.
2. Add OneConfig settings inside the Pause Screen (OneClient) config under an Animations subcategory:
   - Toggle: "Pause Menu Animations" (boolean, default `true`) — when disabled, the pause menu opens and closes instantaneously with zero fade/transition delay.
   - Slider: "Fade In Duration" (0–1000 ms, defaulting to the existing hardcoded fade-in length).
   - Slider: "Fade Out Duration" (0–1000 ms, defaulting to a matching fade-out length).
3. Wire both sliders so they disable/grey out in the UI when "Pause Menu Animations" is off, and ensure setting a duration to 0 ms (or disabling animations) cleanly skips the animation without getting stuck mid-fade or breaking pause menu button clicks/Escape-to-close.
4. Also add easy-win screen open animation controls under Screens (OneClient) if clean and self-contained.
5. In `ChattingButtonRow` and `EmojiChatPicker`, dynamically read `ChatButtons.globalButtonSize()` from Chatting (when present) so the chat Emoji Picker button scales, aligns, and renders its emoji glyph cleanly alongside Chatting's scaled Search/global chat bar buttons, and skip filling the button background when the resolved RGBA alpha is 0.
6. Add a 1.8.9 `Toggle F3 on Key Release` switch in `PolyPlusConfig` (default `true`) and wire `DebugKeyToggle` into `MixinMinecraft.tick()` so pressing F3 combos (such as `F3+B`, `F3+H`, `F3+A`, `F3+T`, `F3+D`, `F3+F`, `F3+P`, `F3+S`, `F3+G`, `F3+C`) does not open the F3 debug screen, while plain F3 / Shift+F3 / Alt+F3 taps toggle cleanly on key release (respecting PolyPlus's Custom F3 keybind).
7. Add an `Emoji Button Shadow` switch in `PolyPlusConfig` (default `true`, hidden when `Chat Emoji` is disabled) and draw a silhouette drop shadow behind the chat Emoji Picker button icon (scaling proportionally with the button size).
8. Add `Pause on Unfocus` (default `true`) and `Pause on Unfocus in Singleplayer` (default `true`, disabled while `Pause on Unfocus` is enabled) switches in `PolyPlusPauseConfig` under `Menu`, wired into 1.8.9 `GameRenderer.render(FJ)V` via `PauseOnUnfocusLogic`, and remove vanilla's hardcoded `500L` ms focus-loss delay so pausing triggers immediately on the first unfocused frame (for both OneClient and Vanilla pause screens).
9. Verify with the 1.8.9 Ornithe Gradle build.
