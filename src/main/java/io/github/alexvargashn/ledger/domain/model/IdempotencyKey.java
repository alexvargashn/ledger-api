package io.github.alexvargashn.ledger.domain.model;

import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record IdempotencyKey(
        UUID key,
        String requestHash,
        Status status,
        UUID responseCode,
        String responseBody,
        UUID transferId,
        Instant createdAt
) {
    public IdempotencyKey {
        Objects.requireNonNull(key, "key cannot be null");
        Objects.requireNonNull(requestHash, "request_hash cannot be null");
    }
}
