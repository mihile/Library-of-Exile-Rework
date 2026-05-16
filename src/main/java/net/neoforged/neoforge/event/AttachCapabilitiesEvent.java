package net.neoforged.neoforge.event;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;

public class AttachCapabilitiesEvent<T> extends Event {
    private final T object;

    public AttachCapabilitiesEvent(T object) {
        this.object = object;
    }

    public T getObject() {
        return object;
    }

    public void addCapability(ResourceLocation id, Object provider) {
    }
}
