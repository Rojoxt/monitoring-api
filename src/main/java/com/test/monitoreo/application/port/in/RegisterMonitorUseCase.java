package com.test.monitoreo.application.port.in;


import com.test.monitoreo.infrastructure.adapter.in.web.dto.MonitorRequest;

public interface RegisterMonitorUseCase {
    void  register(MonitorRequest request);
}