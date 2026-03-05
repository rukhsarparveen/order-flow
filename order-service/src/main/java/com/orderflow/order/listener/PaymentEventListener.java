package com.orderflow.order.listener;

import com.orderflow.common.events.*;
import com.orderflow.order.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventListener {

    private final OrderService orderService;
    private final IdempotencyService idempotencyService;

    @KafkaListener(topics = "payment-events",
            groupId = "order-group",
            concurrency = "3")
    public void listen(Object event) {

        if (event instanceof PaymentSuccessEvent e) {

            if (idempotencyService.isDuplicate(e.getEventId())) return;

            orderService.handlePaymentSuccess(e.getOrderId());
        }

        if (event instanceof PaymentFailedEvent e) {

            if (idempotencyService.isDuplicate(e.getEventId())) return;

            orderService.handlePaymentFailed(e.getOrderId());
        }
    }
}