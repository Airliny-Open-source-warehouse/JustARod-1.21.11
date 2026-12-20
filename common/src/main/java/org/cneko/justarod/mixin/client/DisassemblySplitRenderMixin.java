package org.cneko.justarod.mixin.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.cneko.justarod.client.disassembly.SplitBodyView;
import org.cneko.justarod.client.disassembly.DisassemblyClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class DisassemblySplitRenderMixin {
    @Inject(method="renderLevel",at=@At("TAIL"))
    private void justarod$captureEye(DeltaTracker tracker,CallbackInfo ci) {
        SplitBodyView.capture();
        DisassemblyClient.restoreBodyEntity();
    }
    @Inject(method="close",at=@At("HEAD"))
    private void justarod$closeEyes(CallbackInfo ci) { SplitBodyView.close(); }
}
