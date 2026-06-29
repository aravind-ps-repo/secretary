package com.secretary.knowledge.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Memory {
    private final UUID id;
    private final String content;
    private final MemoryType type;
    private final MemorySource source;
    private final ConfidenceLevel confidenceLevel;
    private final Instant createdAt;

    public Memory(String content, MemoryType type, MemorySource source, ConfidenceLevel confidenceLevel) {
        this(UUID.randomUUID(), content, type, source, confidenceLevel, Instant.now());
    }

    public Memory(UUID id, String content, MemoryType type, MemorySource source, ConfidenceLevel confidenceLevel, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.content = requireText(content, "content");
        this.type = Objects.requireNonNull(type, "type must not be null");
        this.source = Objects.requireNonNull(source, "source must not be null");
        this.confidenceLevel = Objects.requireNonNull(confidenceLevel, "confidenceLevel must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public UUID getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public MemoryType getType() {
        return type;
    }

    public MemorySource getSource() {
        return source;
    }

    public ConfidenceLevel getConfidenceLevel() {
        return confidenceLevel;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value;
    }
}
