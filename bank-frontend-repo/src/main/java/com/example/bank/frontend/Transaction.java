package com.example.bank.frontend;

import java.math.BigDecimal;
import java.time.Instant;

public record Transaction(String id, String accountId, BigDecimal amount, Instant createdAt) {
}
