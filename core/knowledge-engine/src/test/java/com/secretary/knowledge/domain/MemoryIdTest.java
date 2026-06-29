package com.secretary.knowledge.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class MemoryIdTest {

    @Test
    void createsComparableIds() {
        UUID raw = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        MemoryId first = new MemoryId(raw);
        MemoryId second = new MemoryId(raw);

        assertEquals(first, second);
        assertEquals(raw, first.value());
        assertNotEquals(first, new MemoryId(UUID.randomUUID()));
    }
}
