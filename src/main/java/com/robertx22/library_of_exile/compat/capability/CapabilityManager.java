package com.robertx22.library_of_exile.compat.capability;

public class CapabilityManager {
    public static final CapabilityManager INSTANCE = new CapabilityManager();

    public static <T> Capability<T> get(CapabilityToken<T> token) {
        return new Capability<>();
    }

    public <T> void register(Class<T> clazz, Object storage, java.util.function.Supplier<? extends T> factory) {
    }
}
