package com.example.bank.debit;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/debits")
public class DebitController {

    private final DebitLedger ledger;
    private final CreditClient credits;

    public DebitController(DebitLedger ledger, CreditClient credits) {
        this.ledger = ledger;
        this.credits = credits;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction debit(@Valid @RequestBody TransactionRequest request) {
        try {
            return ledger.debit(request.accountId(), request.amount(),
                    () -> credits.totalCredits(request.accountId()));
        } catch (InsufficientFundsException e) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(422), e.getMessage());
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Credit service unavailable");
        }
    }

    @GetMapping("/{accountId}")
    public AccountSummary summary(@PathVariable String accountId) {
        return ledger.summary(accountId);
    }
}
