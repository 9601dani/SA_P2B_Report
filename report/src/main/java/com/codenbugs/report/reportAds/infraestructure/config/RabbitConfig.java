package com.codenbugs.report.reportAds.infraestructure.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    @Value("${rabbitmq.queues.ad_paid}")
    private String adPaidQueue;

    @Value("${rabbitmq.queues.wallet_payment_completed}")
    private String walletPaymentCompletedQueue;

    @Bean
    public Queue adPaidQueue() {
        return new Queue(adPaidQueue, true);
    }

    @Bean
    public Queue walletPaymentCompletedQueue() {
        return new Queue(walletPaymentCompletedQueue, true);
    }
}
