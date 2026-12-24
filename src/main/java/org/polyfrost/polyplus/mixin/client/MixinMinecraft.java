package org.polyfrost.polyplus.mixin.client;

//? if > 1.8.9
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import org.objectweb.asm.Opcodes;
import org.polyfrost.polyplus.client.features.DefaultSettings;
import org.polyfrost.polyplus.client.gui.MenuPanorama;
import org.polyfrost.polyplus.client.utils.ClientPlatform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.input.Keyboard;
import org.polyfrost.polyplus.PolyPlusEntrypoint;
import org.polyfrost.polyplus.client.PolyPlusConfig;
import org.polyfrost.polyplus.client.features.DebugKeyToggle;
import org.spongepowered.asm.mixin.Shadow;
*///?}

@Mixin(value = Minecraft.class, priority = 1500)
public class MixinMinecraft {
    //? if > 1.8.9 {
    @Inject(method = "<init>", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;options:Lnet/minecraft/client/Options;", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER))
    private void polyplus$applyVsyncDefaultBeforeWindow(CallbackInfo ci) {
        DefaultSettings.applyVsyncBeforeWindow();
    }

    @Inject(method = "runTick", at = @At("HEAD"))
    private void polyplus$beginMenuBackdropFrame(boolean renderLevel, CallbackInfo ci) {
        MenuPanorama.beginPass();
    }
    //?} else {
    /*@Shadow public Options options;
    @Shadow public Screen screen;

    @Inject(method = "runGame", at = @At("HEAD"))
    private void polyplus$beginMenuBackdropFrame(CallbackInfo ci) {
        MenuPanorama.beginPass();
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "intValue=59"))
    private int polyplus$hideScreenKey(int key) {
        return PolyPlusEntrypoint.remap(PolyPlusEntrypoint.hideScreen, key);
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "intValue=61"))
    private int polyplus$customDebugKey(int key) {
        return PolyPlusEntrypoint.remap(PolyPlusEntrypoint.customDebug, key);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void polyplus$resetDebugToggleOnOpenScreen(CallbackInfo ci) {
        if (this.screen != null) {
            DebugKeyToggle.reset();
        }
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;handleGuiKeyBindings()V"))
    private void polyplus$toggleDebugOnKeyRelease(CallbackInfo ci) {
        int rawKey = Keyboard.getEventKey();
        int key = rawKey == 0 ? Keyboard.getEventCharacter() + 256 : rawKey;
        int debugKey = PolyPlusEntrypoint.remap(PolyPlusEntrypoint.customDebug, Keyboard.KEY_F3);
        if (DebugKeyToggle.onKeyEvent(PolyPlusConfig.getF3OnKeyRelease(), this.screen != null, debugKey, key, Keyboard.getEventKeyState())) {
            this.options.debugEnabled = !this.options.debugEnabled;
            this.options.debugProfilerEnabled = Screen.hasShiftDown();
            this.options.debugTpsEnabled = Screen.isAltDown();
        }
    }

    @WrapWithCondition(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;debugEnabled:Z", opcode = Opcodes.PUTFIELD))
    private boolean polyplus$deferDebugToggleOnKeyDown(Options options, boolean value) {
        return !PolyPlusConfig.getF3OnKeyRelease();
    }

    @WrapWithCondition(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;debugProfilerEnabled:Z", opcode = Opcodes.PUTFIELD))
    private boolean polyplus$deferDebugProfilerOnKeyDown(Options options, boolean value) {
        return !PolyPlusConfig.getF3OnKeyRelease();
    }

    @WrapWithCondition(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;debugTpsEnabled:Z", opcode = Opcodes.PUTFIELD))
    private boolean polyplus$deferDebugTpsOnKeyDown(Options options, boolean value) {
        return !PolyPlusConfig.getF3OnKeyRelease();
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "intValue=62"))
    private int polyplus$clearShadersKey(int key) {
        return PolyPlusEntrypoint.remap(PolyPlusEntrypoint.clearShaders, key);
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;hasControlDown()Z"))
    private boolean polyplus$dropStackModifier(boolean controlDown) {
        return controlDown || PolyPlusEntrypoint.isDropModifierPressed();
    }
    *///?}

    //? if >= 26.1 {
    @ModifyExpressionValue(method = "renderFrame", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/FramerateLimitTracker;getFramerateLimit()I"))
    //?} elif >= 1.21.4 {
    /*@ModifyExpressionValue(method = "runTick", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/FramerateLimitTracker;getFramerateLimit()I"))
    *///?} elif > 1.8.9 {
    /*@ModifyExpressionValue(method = "runTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getFramerateLimit()I"))
    *///?} else {
    /*@ModifyExpressionValue(method = {"runGame", "isFramerateValid"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getFramerateLimit()I"))
    *///?}
    private int polyplus$throttleMinimizedMenu(int limit) {
        return ClientPlatform.INSTANCE.menuFrameLimit(limit);
    }
}
