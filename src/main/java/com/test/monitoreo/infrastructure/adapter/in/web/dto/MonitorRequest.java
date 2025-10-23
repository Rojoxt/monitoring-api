package com.test.monitoreo.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotNull;

public record MonitorRequest(
        @NotNull String name,
        @NotNull String email,
        @NotNull String module,
        @NotNull String urlSearch,
        @NotNull Boolean isAvailable,
        @NotNull String moduleId,
        @NotNull Boolean isSubmodule
) {}