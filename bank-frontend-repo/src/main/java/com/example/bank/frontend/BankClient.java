package com.example.bank.frontend;

import java.math.BigDecimal;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BankClient {

    private final RestClient creditApi;
    private final RestClient debitApi;

    public BankClient(RestClient.Builder builder,
                      @Value("${bank.credit-service-url}") String creditUrl,
                      @Value("${bank.debit-service-url}") String debitUrl) {
        HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(http);
        factory.setReadTimeout(Duration.ofSeconds(5));
        builder.requestFactory(factory);
        this.creditApi = builder.clone().baseUrl(creditUrl).build();
        this.debitApi = builder.clone().baseUrl(debitUrl).build();
    }

    public AccountSummary credits(String accountId) {
        return get(creditApi, "/api/credits/{id}", accountId);
    }

    public AccountSummary debits(String accountId) {
        return get(debitApi, "/api/debits/{id}", accountId);
    }

    public void credit(String accountId, BigDecimal amount) {
        post(creditApi, "/api/credits", accountId, amount);
    }

    public void debit(String accountId, BigDecimal amount) {
        post(debitApi, "/api/debits", accountId, amount);
    }

    private AccountSummary get(RestClient api, String path, String accountId) {
        return api.get().uri(path, accountId).retrieve().body(AccountSummary.class);
    }

    private void post(RestClient api, String path, String accountId, BigDecimal amount) {
        api.post().uri(path)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("accountId", accountId, "amount", amount))
                .retrieve()
                .toBodilessEntity();
    }
}
