package com.example.bank.credit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for the sample. Replace with a database for real use. */
public class CreditLedger {

    private final Map<String, List<Transaction>> store = new HashMap<>();

    public synchronized Transaction credit(String accountId, BigDecimal amount) {
        Transaction tx = Transaction.of(accountId, amount);
        store.computeIfAbsent(accountId, k -> new ArrayList<>()).add(tx);
        return tx;
    }

    public synchronized AccountSummary summary(String accountId) {
        List<Transaction> list = List.copyOf(store.getOrDefault(accountId, List.of()));
        BigDecimal total = list.stream().map(Transaction::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new AccountSummary(accountId, total, list);
    }
}
