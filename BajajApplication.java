package com.example.bajaj;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.bajaj.service.WebhookService;

@SpringBootApplication
public class BajajApplication implements CommandLineRunner {

    private final WebhookService webhookService;

    public BajajApplication(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    public static void main(String[] args) {
        SpringApplication.run(BajajApplication.class, args);
    }

    @Override
    public void run(String... args) {
        webhookService.executeFlow();
    }
}
