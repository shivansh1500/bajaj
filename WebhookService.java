package com.example.bajaj.service;

import com.example.bajaj.model.GenerateResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void executeFlow() {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", "REG12347");
        requestBody.put("email", "john@example.com");

        ResponseEntity<GenerateResponse> response = restTemplate.postForEntity(url, requestBody, GenerateResponse.class);
        GenerateResponse resp = response.getBody();

        if (resp == null) return;

        String webhookUrl = resp.getWebhook();
        String token = resp.getAccessToken();

        String regNo = "REG12347";
        int lastTwo = Integer.parseInt(regNo.substring(regNo.length() - 2));
        String sqlQuery;

        if (lastTwo % 2 == 0) {
            sqlQuery = "SELECT * FROM employees WHERE salary > 50000;";
        } else {
            sqlQuery = "SELECT dept, COUNT(*) FROM employees GROUP BY dept;";
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        Map<String, String> finalBody = new HashMap<>();
        finalBody.put("finalQuery", sqlQuery);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(finalBody, headers);
        ResponseEntity<String> submitResponse = restTemplate.exchange(webhookUrl, HttpMethod.POST, entity, String.class);

        System.out.println("Submission Response: " + submitResponse.getBody());
    }
}
