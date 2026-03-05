package com.orderflow.payment.listener;

import com.orderflow.common.events.PaymentRequestEvent;
import com.orderflow.payment.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentRequestListener {

    private final PaymentService paymentService;
    private final IdempotencyService idempotencyService;

    @KafkaListener(
            topics = "payment-events",
            groupId = "payment-group",
            concurrency = "3"
    )
    public void listen(PaymentRequestEvent event) {

        if (idempotencyService.isDuplicate(event.getEventId())) {
            return;
        }

        paymentService.processPayment(event);
    }
}