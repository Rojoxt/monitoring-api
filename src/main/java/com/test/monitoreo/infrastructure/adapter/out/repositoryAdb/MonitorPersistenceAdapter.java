package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb;

import com.test.monitoreo.application.port.out.MonitorPersistencePort;
import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto.MonitorDto;
import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto.MonitorErrorDto;
import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.repository.MonitorJdbcRepository;
import com.test.monitoreo.model.Monitor;
import com.test.monitoreo.model.MonitorError;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MonitorPersistenceAdapter implements MonitorPersistencePort {
    private final MonitorJdbcRepository repository;

    @Override
    public void save(Monitor monitor) {
        MonitorDto dto = MonitorDto.fromDomain(monitor);
        repository.save(dto);
    }

    @Override
    public void saveError(MonitorError error) {
        MonitorErrorDto errorDto = MonitorErrorDto.fromDomain(error);
        repository.saveError(errorDto);
    }
}