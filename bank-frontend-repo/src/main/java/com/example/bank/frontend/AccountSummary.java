package com.example.bank.frontend;

import java.math.BigDecimal;
import java.util.List;

public record AccountSummary(String accountId, BigDecimal total, List<Transaction> transactions) {
}
