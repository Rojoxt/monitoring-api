package com.test.monitoreo.infrastructure.adapter.out.email.dto;

public record EmailResponse(
        String message,
        Object object
) {}
