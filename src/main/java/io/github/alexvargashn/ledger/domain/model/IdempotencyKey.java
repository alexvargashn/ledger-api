package io.github.alexvargashn.ledger.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record IdempotencyKey(
        String key,
        String requestHash,
        TransferStatus status,
        Integer responseCode,
        String responseBody,
        UUID transferId,
        Instant createdAt
) {
    public IdempotencyKey {
        if(key == null || key.isBlank()) {
            throw new IllegalArgumentException("key cannot be null or blank");
        }
        if(key.length() > 255) {
            throw new IllegalArgumentException("key length cannot exceed 255 characters");
        }
        if(requestHash == null || requestHash.isBlank()) {
            throw new IllegalArgumentException("requestHash cannot be null or blank");
        }
        Objects.requireNonNull(status, "status cannot be null");
        Objects.requireNonNull(createdAt, "createdAt cannot be null");
        if(responseCode != null && (responseCode < 100 || responseCode > 599 )) {
            throw new IllegalArgumentException("responseCode must be a valid HTTP status code");
        }
        if(responseBody != null && responseCode == null) {
            throw new IllegalArgumentException("responseCode is required when responseBody is present");
        }
    }
}
