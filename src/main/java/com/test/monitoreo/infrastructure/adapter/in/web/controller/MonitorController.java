package com.test.monitoreo.infrastructure.adapter.in.web.controller;

import com.test.monitoreo.application.port.in.MonitorProcedureUseCase;
import com.test.monitoreo.application.port.in.RegisterMonitorUseCase;
import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;
import com.test.monitoreo.infrastructure.adapter.in.web.dto.MonitorRequest;
import com.test.monitoreo.shared.BaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1")
@Slf4j
public class MonitorController {

    private final RegisterMonitorUseCase registerMonitorUseCase;
    private final MonitorProcedureUseCase monitorProcedureUseCase;

    @PostMapping("/register-monitor")
    public ResponseEntity<?> register(@RequestBody @Valid MonitorRequest request) {
        registerMonitorUseCase.register(request);
        BaseResponse<?> response = new BaseResponse<>("OK", "Orden enviada con éxito");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/monitor-by-email")
    public Map<String, List<Map<String, Object>>> getMonitorByEmail(@ModelAttribute GetMonitorParam request) {
        return monitorProcedureUseCase.getMonitorByEmail(request);
    }
}