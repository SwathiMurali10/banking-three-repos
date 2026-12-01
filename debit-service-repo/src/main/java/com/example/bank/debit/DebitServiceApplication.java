package com.example.bank.debit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DebitServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DebitServiceApplication.class, args);
    }

    @Bean
    DebitLedger debitLedger() {
        return new DebitLedger();
    }
}
