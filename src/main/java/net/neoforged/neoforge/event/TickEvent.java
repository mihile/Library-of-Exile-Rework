package net.neoforged.neoforge.event;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.Event;

public class TickEvent extends Event {
    public enum Phase {
        START,
        END
    }

    public Phase phase = Phase.END;

    public static class PlayerTickEvent extends TickEvent {
        public final Player player;

        public PlayerTickEvent(Player player) {
            this.player = player;
        }
    }

    public static class ClientTickEvent extends TickEvent {
    }
}
