package com.robertx22.library_of_exile.packets;

import com.robertx22.library_of_exile.utils.LibClientOnly;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.world.entity.player.Player;

public class ExilePacketContext {

    Object forgeCTX;

    public ExilePacketContext(Object forgeCTX) {
        this.forgeCTX = forgeCTX;
    }

    public Player getPlayer() {
        if (forgeCTX instanceof IPayloadContext payloadContext) {
            return payloadContext.player();
        }
        if (forgeCTX instanceof Player player) {
            return player;
        }
        return LibClientOnly.getPlayer();
    }
}
