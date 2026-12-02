package io.github.alexvargashn.ledger.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record Account(
        UUID id,
        String ownerName,
        String currency,
        BigDecimal balance,
        long version,
        Instant createdAt,
        Instant updatedAt
) {

    public Account {
        Objects.requireNonNull(id, "Account ID cannot be null");
        Objects.requireNonNull(ownerName, "Account owner name cannot be null");

        if(ownerName.isBlank()) {
            throw new IllegalArgumentException("Account owner name cannot be null or blank");
        }

        if (currency == null || !currency.matches("^[A-Z]{3}$")) {
            throw new IllegalArgumentException("Invalid currency code");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        if(version < 0) {
            throw new IllegalArgumentException("Account version cannot be negative");
        }
    }
}
