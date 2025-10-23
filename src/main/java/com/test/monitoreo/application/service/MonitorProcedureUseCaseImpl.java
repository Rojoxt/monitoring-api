package com.test.monitoreo.application.service;

import com.test.monitoreo.application.port.in.MonitorProcedureUseCase;
import com.test.monitoreo.application.port.out.MonitorProcedurePort;
import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MonitorProcedureUseCaseImpl implements MonitorProcedureUseCase {
    private final MonitorProcedurePort monitorProcedurePort;

    @Override
    public Map<String, List<Map<String, Object>>> getMonitorByEmail(GetMonitorParam request) {
        return monitorProcedurePort.getMonitorByEmailReactive(request);
    }
}