package com.test.monitoreo.infrastructure.adapter.out.email;

import com.test.monitoreo.application.port.out.EmailClientPort;
import com.test.monitoreo.infrastructure.adapter.out.email.dto.EmailRequest;
import com.test.monitoreo.infrastructure.adapter.out.email.dto.EmailResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class EmailClientAdapter implements EmailClientPort {

    private final WebClient webClient;

    public EmailClientAdapter(@Qualifier("emailClient")WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<Void> sendEmail(EmailRequest dto) {
        return webClient
                .post()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/send-email")
                        .build()
                )
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(EmailResponse.class)
                .doOnError(ex -> log.error("Error al enviar correo {}",ex.getMessage(), ex))
                .then();
    }
}
