package ru.banya.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.banya.ClientHeat;

// Дымка жара рисуется под всем HUD, чтобы не закрашивать хотбар и чат
@Mixin(Gui.class)
public class GuiMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void banya$renderHeat(GuiGraphics graphics, DeltaTracker delta, CallbackInfo ci) {
        ClientHeat.render(graphics, delta);
    }
}
