package com.test.monitoreo.application.service;

import com.test.monitoreo.application.port.out.EmailClientPort;
import com.test.monitoreo.infrastructure.adapter.out.email.dto.EmailRequest;
import com.test.monitoreo.model.Monitor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportMailService {

    private final EmailClientPort emailClientPort;

    @Value("${by.email.context}")
    String emailContext;

    @Value("${recipient.address}")
    private String recipientString;

    public void generateAndSendReport(Monitor monitor) {
        if (Objects.equals(emailContext, "TEST")) {
            return;
        }

        List<String> recipients = Arrays.stream(recipientString.split(";"))
                .map(String::trim) // Trim any whitespace from each email address
                .toList();

        String subject = "";
        if (monitor.isSubmodule()) {
            subject = String.format("Submódulo Caído - %s -%s", monitor.getModule(), emailContext);
        } else {
            subject = String.format("Módulo Caído - %s -%s", monitor.getModule(), emailContext);
        }

        String body = buildBody(monitor, subject);
        emailClientPort.sendEmail(new EmailRequest(recipients,subject,body));

    }

    private String buildBody(Monitor monitor, String moduleType) {
        String row = String.format(
                "<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>",
                monitor.getError().getModuleId(),
                monitor.getError().getErrorDate(),
                monitor.getError().getErrorMessage(),
                monitor.getError().getUrl()

        );

        return """
                   <p>Estimados,</p>
                <p>Se ha detectado que el siguiente %s ha caído:</p>
                <table border="1" cellspacing="0" cellpadding="5" style="border-collapse:collapse;">
                    <thead style="background-color:#f2f2f2;">
                        <tr>
                            <th>ID</th>
                            <th>Fecha de caída</th>
                            <th>Mensaje</th>
                            <th>Url</th>
                        </tr>
                    </thead>
                    <tbody>
                        %s
                    </tbody>
                </table>
                <p>Saludos,<br/>Equipo puc</p>
                """.formatted(moduleType, row);
    }
}