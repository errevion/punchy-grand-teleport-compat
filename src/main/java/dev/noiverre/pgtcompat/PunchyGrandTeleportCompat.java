package dev.noiverre.pgtcompat;

import net.fabricmc.api.ClientModInitializer;

public final class PunchyGrandTeleportCompat implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Compatibility is handled by ShoulderCameraControllerMixin.
    }
}
