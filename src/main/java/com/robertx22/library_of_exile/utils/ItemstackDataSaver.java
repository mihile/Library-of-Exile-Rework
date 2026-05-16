package com.robertx22.library_of_exile.utils;

import com.robertx22.library_of_exile.registry.IGUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.function.Supplier;


public class ItemstackDataSaver<T> implements IGUID {

    String id;
    Class<T> clazz;
    Supplier<T> constructor;

    public ItemstackDataSaver(String id, Class<T> clazz, Supplier<T> constructor) {
        this.id = id;
        this.clazz = clazz;
        this.constructor = constructor;

        if (AllItemStackSavers.ALL.stream()
                .noneMatch(x -> x.GUID()
                        .equals(GUID()))) {
            AllItemStackSavers.ALL.add(this);
        }

    }

    public Supplier<T> getConstructor() {
        return constructor;
    }

    public Class<T> getClazz() {
        return clazz;
    }

    public boolean has(ItemStack stack) {
        return stack != null && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).contains(id);
    }

    public T loadFrom(ItemStack stack) {

        if (stack == null) {
            return null;
        }
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag.isEmpty()) {
            return null;
        }

        T object = LoadSave.Load(clazz, constructor.get(), tag, id);

        return object;

    }

    public void saveTo(ItemStack stack, T object) {
        this.saveToObject(stack, object);
    }

    public void saveToObject(ItemStack stack, Object object) {
        if (stack == null) {
            return;
        }

        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (object != null) {
            LoadSave.Save(object, tag, id);
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }

    }

    @Override
    public String GUID() {
        return id;
    }
}
