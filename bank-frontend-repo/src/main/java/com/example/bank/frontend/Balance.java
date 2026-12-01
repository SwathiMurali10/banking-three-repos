package com.example.bank.frontend;

import java.math.BigDecimal;

public final class Balance {

    private Balance() {
    }

    public static BigDecimal of(AccountSummary credits, AccountSummary debits) {
        return credits.total().subtract(debits.total());
    }
}
