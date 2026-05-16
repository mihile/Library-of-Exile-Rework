package com.robertx22.library_of_exile.deferred;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.function.Supplier;

@SuppressWarnings({"rawtypes", "unchecked"})
public class RegObj<T> {

    public RegObj(DeferredHolder obj) {
        this.obj = obj;
    }

    private final DeferredHolder obj;

    //DO NOT CALL THIS BEFORE THE FORGE'S REGISTRY EVENT FOR THIS TYPE HAS BEEN CALLED
    public T get() {
        return (T) obj.get();
    }

    public DeferredHolder getRegistryObject() {
        return obj;
    }

    public static <R, I extends R> RegObj<I> register(String id, Supplier<I> sup, DeferredRegister<R> register) {
        DeferredHolder<R, I> reg = register.register(id, sup);
        RegObj<I> wrapper = new RegObj<I>(reg);
        return wrapper;
    }

}
