package com.test.monitoreo.application.port.in;


import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;

import java.util.List;
import java.util.Map;

public interface MonitorProcedureUseCase {
    Map<String, List<Map<String, Object>>> getMonitorByEmail(GetMonitorParam params);
}