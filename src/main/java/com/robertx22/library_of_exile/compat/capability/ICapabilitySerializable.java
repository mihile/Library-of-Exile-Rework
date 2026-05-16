package com.robertx22.library_of_exile.compat.capability;

public interface ICapabilitySerializable<T> {
    T serializeNBT();

    void deserializeNBT(T nbt);
}
