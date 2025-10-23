package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb;

import com.test.monitoreo.application.port.out.MonitorProcedurePort;
import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;
import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.procedures.MonitorJdbcProcedures;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class MonitorProcedureAdapter implements MonitorProcedurePort {
    private final MonitorJdbcProcedures monitorJdbcProcedures;

    @Override
    public Map<String, List<Map<String, Object>>> getMonitorByEmailReactive(GetMonitorParam request) {
        return monitorJdbcProcedures.getMonitorByEmail(request);
    }
}