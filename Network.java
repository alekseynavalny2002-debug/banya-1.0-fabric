package ru.banya;

import io.netty.buffer.ByteBuf;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public class Network {
    public static void register() {
        PayloadTypeRegistry.playS2C().register(Heat.TYPE, Heat.STREAM_CODEC);
    }

    public static void sendHeat(ServerPlayer player, int temperature, boolean danger) {
        ServerPlayNetworking.send(player, new Heat(temperature, danger));
    }

    public record Heat(int temperature, boolean danger) implements CustomPacketPayload {
        public static final Type<Heat> TYPE = new Type<>(Banya.id("heat"));
        public static final StreamCodec<ByteBuf, Heat> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.INT, Heat::temperature,
                ByteBufCodecs.BOOL, Heat::danger,
                Heat::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}
