package io.github.alexvargashn.ledger.infrastructure.out.persistence.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accounts", schema = "ledger")
public class AccountJpaEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    UUID id;

    @Column(name = "owner_name", nullable = false, length = 255)
    String ownerName;

    @Column(name = "currency", nullable = false, length = 3)
    String currency;

    @Column(name = "balance",  nullable = false, precision = 19, scale = 4)
    BigDecimal balance;

    @Version
    @Column(name = "version", nullable = false)
    long version;

    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    protected AccountJpaEntity() {}

    public AccountJpaEntity(UUID id, String ownerName, String currency, BigDecimal balance) {
        this.id = id;
        this.ownerName = ownerName;
        this.currency = currency;
        this.balance = balance;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        if (this.createdAt == null) {
            this.createdAt = now;
        }
        if (this.updatedAt == null) {
            this.updatedAt = now;
        }
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
