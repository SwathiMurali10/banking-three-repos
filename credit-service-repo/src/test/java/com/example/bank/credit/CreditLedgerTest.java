package com.example.bank.credit;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CreditLedgerTest {

    @Test
    void addsUpCreditsPerAccount() {
        CreditLedger ledger = new CreditLedger();
        ledger.credit("A1", new BigDecimal("100.50"));
        ledger.credit("A1", new BigDecimal("20.00"));
        ledger.credit("B2", new BigDecimal("5.00"));

        assertThat(ledger.summary("A1").total()).isEqualByComparingTo("120.50");
        assertThat(ledger.summary("A1").transactions()).hasSize(2);
    }
}
