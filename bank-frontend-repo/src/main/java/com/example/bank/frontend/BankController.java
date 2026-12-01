package com.example.bank.frontend;

import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BankController {

    private final BankClient bank;

    public BankController(BankClient bank) {
        this.bank = bank;
    }

    @GetMapping("/")
    public String home(@RequestParam(defaultValue = "ACC1001") String accountId, Model model) {
        model.addAttribute("accountId", accountId);
        try {
            AccountSummary credits = bank.credits(accountId);
            AccountSummary debits = bank.debits(accountId);
            model.addAttribute("credits", credits);
            model.addAttribute("debits", debits);
            model.addAttribute("balance", Balance.of(credits, debits));
        } catch (RestClientException e) {
            model.addAttribute("unavailable", true);
        }
        return "index";
    }

    @PostMapping("/transactions")
    public String submit(@RequestParam String accountId,
                         @RequestParam BigDecimal amount,
                         @RequestParam String type,
                         RedirectAttributes redirect) {
        try {
            switch (type) {
                case "credit" -> bank.credit(accountId, amount);
                case "debit" -> bank.debit(accountId, amount);
                default -> throw new IllegalArgumentException("Unknown type");
            }
            redirect.addFlashAttribute("message", "Transaction successful");
        } catch (RestClientResponseException e) {
            int status = e.getStatusCode().value();
            redirect.addFlashAttribute("message", switch (status) {
                case 422 -> "Insufficient funds";
                case 400 -> "Invalid account or amount";
                default -> "Service error (" + status + ")";
            });
        } catch (RestClientException e) {
            redirect.addFlashAttribute("message", "Service unavailable. Check the balance before retrying.");
        }
        redirect.addAttribute("accountId", accountId);
        return "redirect:/";
    }
}
