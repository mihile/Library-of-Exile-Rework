package com.robertx22.library_of_exile.main;

import io.netty.buffer.Unpooled;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import com.robertx22.library_of_exile.compat.SimpleChannel;

import java.util.HashMap;

public class Packets {

    static HashMap<ResourceLocation, SimpleChannel> channels = new HashMap<>();

    public static <T> void sendToClient(Player player, MyPacket<T> packet) {
        if (!(player instanceof ServerPlayer)) {
            ExileLog.get().debug("skip sending packet " + packet.getIdentifier().getPath() + "　to client!");
            return;
        }
        try {
            FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
            packet.saveToData(buf);

            channels.get(packet.getIdentifier())
                    .sendTo(packet, (ServerPlayer) player);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T> void sendToServer(MyPacket<T> packet) {
        try {
            FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
            packet.saveToData(buf);

            channels.get(packet.getIdentifier())
                    .sendToServer(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T> void registerClientToServerPacket(SimpleChannel channel, MyPacket<T> packet, int id) {
        channels.put(packet.getIdentifier(), channel);

        channel.registerClientToServerMessage(
                id,
                (Class<MyPacket<T>>) packet.getClass(), // todo
                packet.getIdentifier(),
                MyPacket::saveToData,
                packet::loadFromDataUSETHIS,
                MyPacket::handle
        );
    }

    public static <T> void registerServerToClient(SimpleChannel channel, MyPacket<T> packet, int id) {
        channels.put(packet.getIdentifier(), channel);

        channel.registerServerToClientMessage(
                id,
                (Class<MyPacket<T>>) packet.getClass(), // todo
                packet.getIdentifier(),
                MyPacket::saveToData,
                packet::loadFromDataUSETHIS,
                MyPacket::handle
        );

        // ClientSidePacketRegistry.INSTANCE.register(packet.getIdentifier(), packet);
    }

    public static void sendToTracking(MyPacket msg, BlockPos pos, Level world) {
        if (world.isClientSide || msg == null) {
            return;
        }
        SimpleChannel channel = channels.get(msg.getIdentifier());
        if (channel != null) {
            channel.sendToTracking(msg, world, pos);
        }
    }

    public static void sendToTracking(MyPacket msg, Entity en) {
        if (en.level().isClientSide || msg == null) {
            return;
        }
        SimpleChannel channel = channels.get(msg.getIdentifier());
        if (channel != null) {
            channel.sendToTracking(msg, en);
            if (en instanceof Player p) {
                sendToClient(p, msg);
            }
        }
    }

}
