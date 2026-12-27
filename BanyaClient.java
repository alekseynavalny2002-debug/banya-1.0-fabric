package ru.banya;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.world.item.component.DyedItemColor;

public class BanyaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ColorProviderRegistry.ITEM.register(
                (stack, tintIndex) -> tintIndex == 0 ? DyedItemColor.getOrDefault(stack, -1) : -1,
                Banya.HAT);
        ClientPlayNetworking.registerGlobalReceiver(Network.Heat.TYPE,
                (heat, context) -> ClientHeat.update(heat.temperature(), heat.danger()));
    }
}
