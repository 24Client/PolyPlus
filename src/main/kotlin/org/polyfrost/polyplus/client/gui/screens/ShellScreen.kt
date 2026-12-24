@file:OptIn(ExperimentalOneConfigUiApi::class)

package org.polyfrost.polyplus.client.gui.screens

import androidx.compose.runtime.Composable
import net.minecraft.client.gui.screens.Screen
import org.polyfrost.oneconfig.api.ui.v1.ExperimentalOneConfigUiApi
import org.polyfrost.oneconfig.api.ui.v1.OneConfigPrefs
import org.polyfrost.oneconfig.api.ui.v1.platform.OneConfigComposeScreen
import org.polyfrost.polyplus.client.PolyPlusScreensConfig
import org.polyfrost.polyplus.client.gui.screens.world.WorldShellScreen
import org.polyfrost.polyplus.client.lobby.LobbyScene
import org.polyfrost.polyplus.client.utils.ClientPlatform
//? if > 1.8.9 {
import java.nio.file.Path
import org.polyfrost.polyplus.client.gui.screens.packs.PackDrops
//?}

interface ScreenHost {
    val shell: ScreenShell
    fun back()
    fun open(screen: Screen?)
}

abstract class ShellScreen(
    final override val shell: ScreenShell,
    val parent: Screen?,
) : OneConfigComposeScreen(previous = parent), ScreenHost {
    abstract val shellTitle: String

    open val chrome: Boolean get() = true

    open val revealLift: Boolean get() = true

    internal val switchable: Boolean get() = chrome && !(this is WorldShellScreen && shell == ScreenShell.Lobby)

    internal val switchHint: Boolean by lazy { switchable && VanillaScreenHint.claim() }

    private var openedNanos = 0L

    override fun init() {
        if (openedNanos == 0L) openedNanos = System.nanoTime()
        super.init()
    }

    override fun blurAlpha(): Float {
        if (!blurBackground || OneConfigPrefs.reduceTransparency) return 0f
        val fadeInMs = PolyPlusScreensConfig.effectiveFadeInMillis()
        if (fadeInMs <= 0f || !OneConfigPrefs.animationsEnabled) return 1f
        val start = openedNanos.takeIf { it > 0L } ?: return 0f
        return ((System.nanoTime() - start) / (fadeInMs * 1_000_000f)).coerceIn(0f, 1f)
    }

    override val pausesGame: Boolean get() = shell == ScreenShell.InGame

    override val blurBackground: Boolean get() = shell == ScreenShell.InGame

    override val dimBackground: Boolean get() = shell == ScreenShell.InGame

    override val panoramaBackground: Boolean get() = shell != ScreenShell.Lobby || !LobbyScene.showing()

    //? if > 1.8.9 {
    override fun onFilesDrop(files: List<Path>) {
        if (!PackDrops.drop(files)) super.onFilesDrop(files)
    }
    //?}

    override fun back() = ClientPlatform.setScreen(parent)

    override fun open(screen: Screen?) = ClientPlatform.setScreen(screen)

    @Composable
    abstract fun Body()

    @Composable
    override fun Content() {
        ShellFrame(this, shellTitle) { Body() }
    }
}
