package dev.noiverre.pgtcompat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;

public final class TeleportState {
    private static final Logger LOGGER = LoggerFactory.getLogger("Punchy Grand Teleport Compat");
    private static Method transitionRunning;
    private static boolean lookupAttempted;
    private static boolean warned;

    private TeleportState() {
    }

    public static boolean isTransitionRunning() {
        if (!lookupAttempted) {
            lookupAttempted = true;
            try {
                Class<?> controller = Class.forName(
                        "dev.codex.gtaliketeleport.TeleportTransitionController",
                        false,
                        TeleportState.class.getClassLoader());
                transitionRunning = controller.getMethod("shouldBlockGameplayInput");
            } catch (ReflectiveOperationException | LinkageError exception) {
                warnOnce(exception);
                return false;
            }
        }

        if (transitionRunning == null) {
            return false;
        }

        try {
            return (boolean) transitionRunning.invoke(null);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            warnOnce(exception);
            return false;
        }
    }

    private static void warnOnce(Throwable exception) {
        if (!warned) {
            warned = true;
            LOGGER.error("Could not read Grand Teleport transition state; Punchy camera behavior will be left unchanged.", exception);
        }
    }
}
