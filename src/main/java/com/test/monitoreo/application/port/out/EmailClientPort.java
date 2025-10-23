package com.test.monitoreo.application.port.out;


import com.test.monitoreo.infrastructure.adapter.out.email.dto.EmailRequest;
import reactor.core.publisher.Mono;

public interface EmailClientPort {
    Mono<Void> sendEmail(EmailRequest dto);
}