package net.neoforged.neoforge.network;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.simple.SimpleChannel;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class NetworkRegistry {
    public static SimpleChannel newSimpleChannel(ResourceLocation id, Supplier<String> version, Predicate<String> clientAccepted, Predicate<String> serverAccepted) {
        return new SimpleChannel();
    }
}
