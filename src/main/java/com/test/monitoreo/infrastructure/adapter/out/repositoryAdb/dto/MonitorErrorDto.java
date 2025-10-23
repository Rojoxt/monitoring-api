package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto;


import com.test.monitoreo.model.MonitorError;

import java.time.LocalDateTime;

public record MonitorErrorDto(
        int moduleId,
        char isSubmodule,
        LocalDateTime date,
        String errorMessage,
        String url
) {
    public static MonitorErrorDto fromDomain(MonitorError error) {
        if (error == null) {
            // Puedes devolver null, un objeto por defecto, o lanzar una excepción
            throw new IllegalArgumentException("El objeto MonitorError no puede ser nulo.");
        }
        return new MonitorErrorDto(
                error.getModuleId(),
                error.isSubmodule() ? '1' : '0',
                error.getErrorDate(),
                error.getErrorMessage(),
                error.getUrl()
        );
    }
}