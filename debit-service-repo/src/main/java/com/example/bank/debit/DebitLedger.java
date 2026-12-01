package com.example.bank.debit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * In-memory store for the sample. "synchronized" prevents two debits from spending the same
 * money, but only with a single running instance. Real systems need a database transaction.
 */
public class DebitLedger {

    private final Map<String, List<Transaction>> store = new HashMap<>();

    public synchronized Transaction debit(String accountId, BigDecimal amount,
                                          Supplier<BigDecimal> totalCredits) {
        BigDecimal available = totalCredits.get().subtract(summary(accountId).total());
        if (amount.compareTo(available) > 0) {
            throw new InsufficientFundsException();
        }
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
