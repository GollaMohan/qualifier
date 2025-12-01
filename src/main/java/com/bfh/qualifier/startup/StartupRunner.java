package com.bfh.qualifier.startup;

import com.bfh.qualifier.model.WebhookResponse;
import com.bfh.qualifier.service.ProblemSolverService;
import com.bfh.qualifier.service.SubmitService;
import com.bfh.qualifier.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private WebhookService webhookService;

    @Autowired
    private ProblemSolverService problemSolverService;

    @Autowired
    private SubmitService submitService;

    @Override
    public void run(String... args) throws Exception {

        // Step 1: Generate Webhook
        WebhookResponse response = webhookService.generateWebhook();

        System.out.println("WEBHOOK URL : " + response.getWebhook());
        System.out.println("ACCESS TOKEN: " + response.getAccessToken());

        // Step 2: Solve SQL based on REG
        String finalQuery = problemSolverService.solveProblem("REG72226");

        System.out.println("FINAL SQL QUERY:");
        System.out.println(finalQuery);

        // Step 3: Submit final SQL query
        submitService.submitFinalQuery(
                response.getWebhook(),
                response.getAccessToken(),
                finalQuery
        );
    }
}
