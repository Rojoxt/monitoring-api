package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto;


import com.test.monitoreo.model.Monitor;

import java.time.LocalDateTime;

public record MonitorDto(
        String name,
        String email,
        LocalDateTime date,
        String module,
        int moduleId,
        String url,
        char isAvailable ,
        char isSubmodule
) {
    public static MonitorDto fromDomain(Monitor monitor) {
        return new MonitorDto(
                monitor.getName(),
                monitor.getEmail(),
                monitor.getDate(),
                monitor.getModule(),
                monitor.getModuleId(),
                monitor.getUrl(),
                monitor.isAvailable() ? '1' : '0',
                monitor.isSubmodule() ? '1' : '0'
        );
    }
}