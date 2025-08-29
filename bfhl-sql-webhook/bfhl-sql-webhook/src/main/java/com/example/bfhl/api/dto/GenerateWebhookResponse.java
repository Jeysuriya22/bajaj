package com.example.bfhl.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GenerateWebhookResponse(String webhook, String accessToken) {}
