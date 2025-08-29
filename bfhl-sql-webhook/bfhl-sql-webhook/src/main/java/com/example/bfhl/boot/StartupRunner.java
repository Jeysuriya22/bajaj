package com.example.bfhl.boot;

import com.example.bfhl.api.HiringClient;
import com.example.bfhl.api.dto.GenerateWebhookRequest;
import com.example.bfhl.api.dto.GenerateWebhookResponse;
import com.example.bfhl.config.AppProperties;
import com.example.bfhl.logic.SqlSolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final HiringClient client;
    private final AppProperties props;

    public StartupRunner(HiringClient client, AppProperties props) {
        this.client = client;
        this.props = props;
    }

    @Override
    public void run(String... args) {
        var c = props.getCandidate();
        var request = new GenerateWebhookRequest(c.getName(), c.getRegNo(), c.getEmail());

        // Step 1: Call generateWebhook
        GenerateWebhookResponse gw =
            client.generateWebhook(request)
                  .doOnError(e -> log.error("Failed to generate webhook", e))
                  .block();

        if (gw == null) {
            log.error("No response from generateWebhook — stopping.");
            return;
        }

        log.info("Webhook URL: {}", gw.webhook());
        log.info("Access token (masked): {}***", 
                 gw.accessToken() != null && gw.accessToken().length() > 4
                        ? gw.accessToken().substring(0, 4) : "null");

        // Step 2: Build final SQL query
        String finalQuery = SqlSolver.buildFinalQuery(c.getRegNo());
        log.info("Prepared finalQuery (preview):\n{}", finalQuery);

        // Step 3: Submit if enabled
        if (props.isSubmitEnabled()) {
            client.submitFinalQuery(gw.webhook(), gw.accessToken(), finalQuery, props.isAuthBearerPrefix())
                  .doOnSuccess(v -> log.info("Final query submitted successfully."))
                  .doOnError(e -> log.error("Submission failed", e))
                  .block();
        } else {
            log.warn("Submission skipped (app.submit-enabled=false). Flip it to true when ready.");
        }
    }
}
