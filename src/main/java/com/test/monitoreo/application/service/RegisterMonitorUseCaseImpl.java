package com.test.monitoreo.application.service;

import com.test.monitoreo.application.port.in.RegisterMonitorUseCase;
import com.test.monitoreo.application.port.out.MonitorPersistencePort;
import com.test.monitoreo.infrastructure.adapter.in.web.dto.MonitorRequest;
import com.test.monitoreo.infrastructure.adapter.in.web.mapper.MonitorMapper;
import com.test.monitoreo.model.Monitor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegisterMonitorUseCaseImpl implements RegisterMonitorUseCase {

    private final MonitorPersistencePort monitorPersistencePort;
    private final MonitorMapper mapper;
    private final ReportMailService reportMailService;

    @Override
    public void register(MonitorRequest request) {

        Monitor monitor = mapper.toDomain(request);
        // "isAvailable == true" significa que NO hubo ERROR 5xx
        boolean serverError5xx = !monitor.isAvailable();

        // --- Paso 1: Guardar siempre el monitor ---
        monitorPersistencePort.save(monitor);

        // --- Paso 2: Guardar error SOLO si hubo 5xx ---
        if (serverError5xx) {
            log.warn("⚠️ [Paso 2] Se detectó 5xx. Guardando error...");

            monitor.registerError("Error 5xx detectado en la API.");
            monitorPersistencePort.saveError(monitor.getError());
            // Enviar reporte por correo de forma asíncrona (opcional)
            reportMailService.generateAndSendReport(monitor);
        }
    }
}