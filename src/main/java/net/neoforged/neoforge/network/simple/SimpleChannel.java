package net.neoforged.neoforge.network.simple;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.NetworkDirection;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class SimpleChannel {
    public <T> void registerMessage(int id, Class<T> type, BiConsumer<T, net.minecraft.network.FriendlyByteBuf> encoder,
                                    Function<net.minecraft.network.FriendlyByteBuf, T> decoder,
                                    BiConsumer<T, Supplier<net.neoforged.neoforge.network.NetworkEvent.Context>> handler,
                                    Optional<NetworkDirection> direction) {
    }

    public <T> void registerMessage(int id, Class<T> type, BiConsumer<T, net.minecraft.network.FriendlyByteBuf> encoder,
                                    Function<net.minecraft.network.FriendlyByteBuf, T> decoder,
                                    BiConsumer<T, Supplier<net.neoforged.neoforge.network.NetworkEvent.Context>> handler) {
    }

    public void sendToServer(Object packet) {
    }

    public void sendTo(Object packet, ServerPlayer player) {
    }
}
