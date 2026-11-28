package com.vitortgonzaga.fincore.transfer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transfers")
public class Transfer {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "from_account_id", nullable = false)
    private UUID fromAccountId;

    @Column(name = "to_account_id", nullable = false)
    private UUID toAccountId;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Transfer(BigDecimal amount, UUID fromAccountId, UUID toAccountId){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be bigger than zero");
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Amount must have at most 2 decimal places");
        }

        if (fromAccountId == null || toAccountId == null){
            throw new IllegalArgumentException("Both accounts should be valid");
        }

        if (fromAccountId.equals(toAccountId)){
            throw new IllegalArgumentException("Accounts should be different");
        }




        this.id = UUID.randomUUID();
        this.fromAccountId = fromAccountId ;
        this.toAccountId = toAccountId;
        this.amount = amount.setScale(2);
        this.createdAt = Instant.now();
    }

    protected Transfer(){
    }

    public UUID getId() {
        return id;
    }

    public UUID getFromAccountId() {
        return fromAccountId;
    }

    public UUID getToAccountId() {
        return toAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
