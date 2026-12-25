package dev.noiverre.pgtcompat.mixin;

import dev.noiverre.pgtcompat.TeleportState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "punchymoves.client.camera.ShoulderCameraController")
public abstract class ShoulderCameraControllerMixin {
    @Inject(method = "isActive", at = @At("HEAD"), cancellable = true)
    private static void pgtcompat$suspendShoulderCameraDuringTeleport(
            CallbackInfoReturnable<Boolean> cir) {
        if (TeleportState.isTransitionRunning()) {
            cir.setReturnValue(false);
        }
    }
}
