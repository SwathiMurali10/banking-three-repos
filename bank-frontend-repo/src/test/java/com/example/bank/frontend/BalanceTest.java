package com.example.bank.frontend;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class BalanceTest {

    @Test
    void balanceIsCreditsMinusDebits() {
        AccountSummary credits = new AccountSummary("A1", new BigDecimal("100.00"), List.of());
        AccountSummary debits = new AccountSummary("A1", new BigDecimal("40.00"), List.of());

        assertThat(Balance.of(credits, debits)).isEqualByComparingTo("60.00");
    }
}
