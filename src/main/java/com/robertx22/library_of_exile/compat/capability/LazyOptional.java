package com.robertx22.library_of_exile.compat.capability;

import java.util.Optional;
import java.util.function.Supplier;

public class LazyOptional<T> {
    private final T value;

    private LazyOptional(T value) {
        this.value = value;
    }

    public static <T> LazyOptional<T> of(Supplier<T> supplier) {
        return new LazyOptional<>(supplier.get());
    }

    public static <T> LazyOptional<T> empty() {
        return new LazyOptional<>(null);
    }

    @SuppressWarnings("unchecked")
    public <R> LazyOptional<R> cast() {
        return new LazyOptional<>((R) value);
    }

    public T orElse(T other) {
        return value == null ? other : value;
    }

    public Optional<T> resolve() {
        return Optional.ofNullable(value);
    }
}
