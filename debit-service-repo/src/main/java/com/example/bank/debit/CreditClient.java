package com.example.bank.debit;

import java.math.BigDecimal;
import java.net.http.HttpClient;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CreditClient {

    private final RestClient client;

    public CreditClient(RestClient.Builder builder,
                        @Value("${debit.credit-service-url}") String url) {
        HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(http);
        factory.setReadTimeout(Duration.ofSeconds(5));
        this.client = builder.baseUrl(url).requestFactory(factory).build();
    }

    public BigDecimal totalCredits(String accountId) {
        AccountSummary summary = client.get()
                .uri("/api/credits/{id}", accountId)
                .retrieve()
                .body(AccountSummary.class);
        return summary.total();
    }
}
