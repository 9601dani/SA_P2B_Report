package com.codenbugs.report.reportAds.infraestructure.inputAdapter.messagebroker;

import com.codenbugs.report.reportAds.application.useCase.SaveEventUseCase;
import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitEventListener {
    private final SaveEventUseCase saveEventUseCase;

    @RabbitListener(queues = "${rabbitmq.queues.ad_paid}")
    public void handleAdPaidEvent(String message) {
        log.info("Evento recibido [ad.paid]: {}", message);
        saveEventUseCase.saveEvent(ReportEventDomainEntity.builder()
                .id(UUID.randomUUID())
                .eventType("ad.paid")
                .timestamp(Instant.now())
                .payload(message)
                .build());
    }

    @RabbitListener(queues = "${rabbitmq.queues.wallet_payment_completed}")
    public void handleWalletPaymentCompleted(String message) {
        log.info("Evento recibido [wallet.payment.completed]: {}", message);
        saveEventUseCase.saveEvent(ReportEventDomainEntity.builder()
                .id(UUID.randomUUID())
                .eventType("wallet.payment.completed")
                .timestamp(Instant.now())
                .payload(message)
                .build());
    }
}
