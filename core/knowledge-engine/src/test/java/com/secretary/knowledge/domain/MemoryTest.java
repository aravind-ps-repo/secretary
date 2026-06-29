package com.secretary.knowledge.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MemoryTest {

    @Test
    void createsMemoryWithProvidedValues() {
        UUID id = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        Instant createdAt = Instant.parse("2026-01-01T00:00:00Z");

        Memory memory = new Memory(id, "User prefers morning workouts", MemoryType.PREFERENCE,
                MemorySource.USER, ConfidenceLevel.VERIFIED, createdAt);

        assertEquals(id, memory.getId());
        assertEquals("User prefers morning workouts", memory.getContent());
        assertEquals(MemoryType.PREFERENCE, memory.getType());
        assertEquals(MemorySource.USER, memory.getSource());
        assertEquals(ConfidenceLevel.VERIFIED, memory.getConfidenceLevel());
        assertEquals(createdAt, memory.getCreatedAt());
    }

    @Test
    void rejectsBlankContent() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Memory("   ", MemoryType.FACT, MemorySource.USER, ConfidenceLevel.HIGH));

        assertEquals("content must not be blank", exception.getMessage());
    }
}
