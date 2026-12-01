package com.example.bank.credit;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/credits")
public class CreditController {

    private final CreditLedger ledger;

    public CreditController(CreditLedger ledger) {
        this.ledger = ledger;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction credit(@Valid @RequestBody TransactionRequest request) {
        return ledger.credit(request.accountId(), request.amount());
    }

    @GetMapping("/{accountId}")
    public AccountSummary summary(@PathVariable String accountId) {
        return ledger.summary(accountId);
    }
}
