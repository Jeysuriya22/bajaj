package com.example.bfhl.api;

import com.example.bfhl.api.dto.GenerateWebhookRequest;
import com.example.bfhl.api.dto.GenerateWebhookResponse;
import com.example.bfhl.api.dto.SubmissionRequest;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class HiringClient {

    private final WebClient webClient;

    public HiringClient(WebClient.Builder builder) {
        this.webClient = builder
                .defaultHeaders(h -> h.setContentType(MediaType.APPLICATION_JSON))
                .build();
    }

    // Step 1: Call generateWebhook API
    public Mono<GenerateWebhookResponse> generateWebhook(GenerateWebhookRequest request) {
        return webClient.post()
                .uri("https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GenerateWebhookResponse.class);
    }

    // Step 2: Submit final SQL query
    public Mono<Void> submitFinalQuery(String webhookUrlOrFallback, String accessToken,
                                       String finalQuery, boolean prefixBearer) {

        final String authValue = prefixBearer ? "Bearer " + accessToken : accessToken;
        final String url = (webhookUrlOrFallback != null && !webhookUrlOrFallback.isBlank())
                ? webhookUrlOrFallback
                : "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

        return webClient.post()
                .uri(url)
                .headers(h -> h.set("Authorization", authValue))
                .bodyValue(new SubmissionRequest(finalQuery))
                .retrieve()
                .bodyToMono(Void.class);
    }
}
