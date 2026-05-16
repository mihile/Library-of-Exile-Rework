package com.robertx22.library_of_exile.compat;

import com.robertx22.library_of_exile.main.ExileLog;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class SimpleChannel {

    private static final List<SimpleChannel> CHANNELS = new ArrayList<>();
    private static final Set<ResourceLocation> REGISTERED_PAYLOADS = new HashSet<>();

    private final List<MessageRegistration<?>> messages = new ArrayList<>();

    public SimpleChannel() {
        CHANNELS.add(this);
    }

    public <T> void registerMessage(int id, Class<T> type, BiConsumer<T, FriendlyByteBuf> encoder,
                                    Function<FriendlyByteBuf, T> decoder,
                                    BiConsumer<T, Supplier<Object>> handler) {
        registerClientToServerMessage(id, type, null, encoder, decoder, handler);
    }

    public <T> void registerClientToServerMessage(int id, Class<T> type, BiConsumer<T, FriendlyByteBuf> encoder,
                                                  Function<FriendlyByteBuf, T> decoder,
                                                  BiConsumer<T, Supplier<Object>> handler) {
        registerClientToServerMessage(id, type, null, encoder, decoder, handler);
    }

    public <T> void registerClientToServerMessage(int id, Class<T> type, ResourceLocation identifier, BiConsumer<T, FriendlyByteBuf> encoder,
                                                  Function<FriendlyByteBuf, T> decoder,
                                                  BiConsumer<T, Supplier<Object>> handler) {
        messages.add(new MessageRegistration<>(type, identifier, encoder, decoder, handler, true));
    }

    public <T> void registerServerToClientMessage(int id, Class<T> type, BiConsumer<T, FriendlyByteBuf> encoder,
                                                  Function<FriendlyByteBuf, T> decoder,
                                                  BiConsumer<T, Supplier<Object>> handler) {
        registerServerToClientMessage(id, type, null, encoder, decoder, handler);
    }

    public <T> void registerServerToClientMessage(int id, Class<T> type, ResourceLocation identifier, BiConsumer<T, FriendlyByteBuf> encoder,
                                                  Function<FriendlyByteBuf, T> decoder,
                                                  BiConsumer<T, Supplier<Object>> handler) {
        messages.add(new MessageRegistration<>(type, identifier, encoder, decoder, handler, false));
    }

    public void sendToServer(Object packet) {
        PacketDistributor.sendToServer(new LegacyPayload(packet));
    }

    public void sendTo(Object packet, ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, new LegacyPayload(packet));
    }

    public void sendToTracking(Object packet, Entity entity) {
        if (entity.level().isClientSide()) return;
        PacketDistributor.sendToPlayersTrackingEntity(entity, new LegacyPayload(packet));
    }

    public void sendToTracking(Object packet, net.minecraft.world.level.Level world, net.minecraft.core.BlockPos pos) {
        if (world.isClientSide()) return;
        if (world instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new net.minecraft.world.level.ChunkPos(pos), new LegacyPayload(packet));
        }
    }

    public static void registerPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1").optional();
        for (SimpleChannel channel : CHANNELS) {
            for (MessageRegistration<?> message : channel.messages) {
                message.register(registrar);
            }
        }
    }

    private static class MessageRegistration<T> {
        private final Class<T> type;
        private final ResourceLocation identifier;
        private final BiConsumer<T, FriendlyByteBuf> encoder;
        private final Function<FriendlyByteBuf, T> decoder;
        private final BiConsumer<T, Supplier<Object>> handler;
        private final boolean toServer;

        private MessageRegistration(Class<T> type, ResourceLocation identifier, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<Object>> handler, boolean toServer) {
            this.type = type;
            this.identifier = identifier;
            this.encoder = encoder;
            this.decoder = decoder;
            this.handler = handler;
            this.toServer = toServer;
        }

        private void register(PayloadRegistrar registrar) {
            try {
                ResourceLocation id = identifier;
                if (id == null) {
                    T sample = type.getDeclaredConstructor().newInstance();
                    if (!(sample instanceof com.robertx22.library_of_exile.main.MyPacket<?> packet)) {
                        return;
                    }
                    id = packet.getIdentifier();
                }
                if (REGISTERED_PAYLOADS.contains(id)) {
                    return;
                }

                CustomPacketPayload.Type<LegacyPayload> payloadType = new CustomPacketPayload.Type<>(id);
                StreamCodec<RegistryFriendlyByteBuf, LegacyPayload> codec = StreamCodec.of(
                        (buf, payload) -> encoder.accept(type.cast(payload.packet), buf),
                        buf -> {
                            T packet = decoder.apply(buf);
                            if (buf.readableBytes() > 0) {
                                buf.skipBytes(buf.readableBytes());
                            }
                            return new LegacyPayload(packet);
                        }
                );

                if (toServer) {
                    registrar.playToServer(payloadType, codec, this::handle);
                } else {
                    registrar.playToClient(payloadType, codec, this::handle);
                }
                REGISTERED_PAYLOADS.add(id);
            } catch (Exception e) {
                ExileLog.get().warn("Failed to register packet: " + type.getName());
                e.printStackTrace();
            }
        }

        private void handle(LegacyPayload payload, IPayloadContext context) {
            context.enqueueWork(() -> handler.accept(type.cast(payload.packet), () -> context));
        }
    }

    private static class LegacyPayload implements CustomPacketPayload {
        private final Object packet;

        private LegacyPayload(Object packet) {
            this.packet = packet;
        }

        @Override
        public Type<? extends CustomPacketPayload> type() {
            if (packet instanceof com.robertx22.library_of_exile.main.MyPacket<?> myPacket) {
                return new CustomPacketPayload.Type<>(myPacket.getIdentifier());
            }
            return new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("library_of_exile", "unknown"));
        }
    }
}
