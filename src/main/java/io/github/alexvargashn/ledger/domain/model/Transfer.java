package io.github.alexvargashn.ledger.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record Transfer(
        UUID id,
        UUID fromAccountId,
        UUID toAccountId,
        BigDecimal amount,
        String currency,
        TransferStatus status,
        String failureReason,
        Instant createdAt,
        Instant updatedAt
) {
    public Transfer {
        Objects.requireNonNull(id, "Transfer ID cannot be null");
        Objects.requireNonNull(toAccountId, "Transfer To account ID cannot be null");
        Objects.requireNonNull(fromAccountId, "Transfer From account ID cannot be null");
        Objects.requireNonNull(status, "Transfer status cannot be null");
        if( amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 ) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }
        if(fromAccountId.equals(toAccountId)) {
            throw new IllegalArgumentException("Transfer From account ID cannot be the same as To Account");
        }
        if (currency == null || !currency.matches("^[A-Z]{3}$")) {
            throw new IllegalArgumentException("Invalid currency code");
        }
        if (status == TransferStatus.FAILED && (failureReason == null || failureReason.isBlank())) {
            throw new IllegalArgumentException("Transfer status cannot be null or blank");
        }
        if(status == TransferStatus.FAILED) {
            throw new IllegalArgumentException("Transfer has fail: " + failureReason);
        }

    }
}
