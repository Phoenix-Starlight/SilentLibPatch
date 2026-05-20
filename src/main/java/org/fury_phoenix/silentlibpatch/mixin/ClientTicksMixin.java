package org.fury_phoenix.silentlibpatch.mixin;

import net.silentchaos512.lib.SilentLib;
import net.silentchaos512.lib.event.ClientTicks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Queue;

@Mixin(value = ClientTicks.class)
public abstract class ClientTicksMixin {
    @Shadow(remap = false)
    private static volatile Queue<Runnable> scheduledActions;
    @Inject(method = "scheduleAction", at = @At(value = "INVOKE", target = "Lorg/apache/logging/log4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V"), cancellable = true, remap = false)
    private static void patchOverflow(Runnable action, CallbackInfo ci) {
        SilentLib.LOGGER.warn("Too many client tick actions queued! Currently at {} items. Adding '{}'.", scheduledActions.size(), action);
        ci.cancel();
    }
}
