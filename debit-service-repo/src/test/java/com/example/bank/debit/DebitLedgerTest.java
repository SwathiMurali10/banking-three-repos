package com.example.bank.debit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class DebitLedgerTest {

    @Test
    void allowsDebitWithinBalanceAndRejectsOverdraft() {
        DebitLedger ledger = new DebitLedger();
        ledger.debit("A1", new BigDecimal("70.00"), () -> new BigDecimal("100.00"));

        assertThatThrownBy(() ->
                ledger.debit("A1", new BigDecimal("30.01"), () -> new BigDecimal("100.00")))
                .isInstanceOf(InsufficientFundsException.class);
        assertThat(ledger.summary("A1").total()).isEqualByComparingTo("70.00");
    }
}
