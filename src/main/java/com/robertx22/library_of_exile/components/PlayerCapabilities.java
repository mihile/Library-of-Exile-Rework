package com.robertx22.library_of_exile.components;

import net.minecraft.world.entity.player.Player;
import com.robertx22.library_of_exile.compat.capability.Capability;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.HashMap;

public class PlayerCapabilities {
    static HashMap<String, ICap> caps = new HashMap<>();

    public static void register(Capability<? extends ICap> cap, ICap obj) {
        caps.put(obj.getCapIdForSyncing(), obj);
    }

    public static void register(Capability<? extends ICap> cap, String syncid) {
    }

    public static void saveAllOnDeath(PlayerEvent.Clone event) {

        Player current = event.getEntity();

        caps.values()
                .forEach(x -> {
                    try {
                        x.syncToClient(current);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
    }

    public static void syncAllToClient(Player player) {

        try {
            caps.values()
                    .forEach(x -> x.syncToClient(player));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static ICap get(Player player, String id) {
        if (caps.containsKey(id)) {
            return caps.get(id);
        }
        return null;
    }

}
