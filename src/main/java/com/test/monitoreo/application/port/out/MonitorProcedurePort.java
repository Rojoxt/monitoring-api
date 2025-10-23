package com.test.monitoreo.application.port.out;

import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;

import java.util.List;
import java.util.Map;

public interface MonitorProcedurePort {
    Map<String, List<Map<String, Object>>> getMonitorByEmailReactive(GetMonitorParam request);
}