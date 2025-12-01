package com.bfh.qualifier.service;

import com.bfh.qualifier.model.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
@Service
public class WebhookService {

    @Autowired
    private RestTemplate restTemplate;

    public WebhookResponse generateWebhook() {

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> body = new HashMap<>();
        body.put("name", "G Mohan");
        body.put("regNo", "REG72226");    // MUST be this format
        body.put("email", "gollamohan28@gmail.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<WebhookResponse> response =
                restTemplate.exchange(url, HttpMethod.POST, request, WebhookResponse.class);

        return response.getBody();
    }
}
