package com.secretary.knowledge.domain;

import java.util.Objects;
import java.util.UUID;

public final class MemoryId {
    private final UUID value;

    public MemoryId(UUID value) {
        this.value = Objects.requireNonNull(value, "value must not be null");
    }

    public UUID value() {
        return value;
    }

    public static MemoryId newId() {
        return new MemoryId(UUID.randomUUID());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryId that)) {
            return false;
        }
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
