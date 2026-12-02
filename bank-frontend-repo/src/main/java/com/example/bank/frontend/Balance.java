package com.example.bank.frontend;

import java.math.BigDecimal;

public final class Balance {

    private Balance() {
    }

    public static BigDecimal of(AccountSummary credits, AccountSummary debits) {
        System.out.println("test123")
        return credits.total().subtract(debits.total());
    }
}
