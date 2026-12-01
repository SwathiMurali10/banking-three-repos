package com.example.bank.credit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record Transaction(String id, String accountId, BigDecimal amount, Instant createdAt) {

    static Transaction of(String accountId, BigDecimal amount) {
        return new Transaction(UUID.randomUUID().toString(), accountId, amount, Instant.now());
    }
}
