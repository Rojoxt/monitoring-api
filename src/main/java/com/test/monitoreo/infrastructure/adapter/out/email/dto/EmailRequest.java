package com.test.monitoreo.infrastructure.adapter.out.email.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record EmailRequest(
        List<String> recipients,
        String subject,
        @JsonProperty("message") String body
) {}
