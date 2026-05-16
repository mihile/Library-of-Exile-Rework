package net.neoforged.neoforge.capabilities;

public interface ICapabilitySerializable<T> {
    T serializeNBT();

    void deserializeNBT(T nbt);
}
