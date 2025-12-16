package com.example.week2DoubleBookApi.Models;

import com.example.week2DoubleBookApi.enums.EntryType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ledger_entries")
@Getter
@NoArgsConstructor
public class LedgerEntry {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID accountId;
    private UUID transactionId;

    @Enumerated(EnumType.STRING)
    private EntryType entryType;

    private BigDecimal amount;

    private Instant createdAt = Instant.now();

    public LedgerEntry(UUID accountId, UUID transactionId,
                       EntryType entryType, BigDecimal amount) {
        this.accountId = accountId;
        this.transactionId = transactionId;
        this.entryType = entryType;
        this.amount = amount;
    }
}
