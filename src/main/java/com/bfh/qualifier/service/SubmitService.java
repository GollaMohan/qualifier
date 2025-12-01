package com.bfh.qualifier.service;

import com.bfh.qualifier.model.FinalQueryRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class SubmitService {

    @Autowired
    private RestTemplate restTemplate;

    public void submitFinalQuery(String webhookUrl, String token, String finalQuery) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);

        FinalQueryRequest body = new FinalQueryRequest(finalQuery);

        HttpEntity<FinalQueryRequest> request = new HttpEntity<>(body, headers);

        restTemplate.exchange(
                webhookUrl,     // <-- THIS MUST BE USED
                HttpMethod.POST,
                request,
                String.class
        );

        System.out.println("SUBMITTED SUCCESSFULLY!");
    }
}
