package com.test.monitoreo.infrastructure.adapter.in.web.dto;

import java.time.LocalDate;

public record GetMonitorParam(
        String email,           // puede venir null
        LocalDate startDate,    // puede venir null
        LocalDate endDate,      // puede venir null
        Integer pageNumber,       // default 1 si es null
        Integer pageSize,
        Integer moduleId
) {}