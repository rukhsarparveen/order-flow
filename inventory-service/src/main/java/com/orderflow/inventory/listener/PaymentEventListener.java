package com.orderflow.inventory.listener;

import com.orderflow.common.events.PaymentFailedEvent;
import com.orderflow.common.kafka.KafkaTopics;
import com.orderflow.inventory.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventListener {

    private final InventoryService inventoryService;
    private final IdempotencyService idempotencyService;

    @KafkaListener(
            topics = KafkaTopics.PAYMENT_EVENTS,
            groupId = "inventory-group",
            concurrency = "3"
    )
    public void listen(PaymentFailedEvent event) {

        if (idempotencyService.isDuplicate(event.getEventId())) {
            return;
        }

        inventoryService.releaseInventory(
                event.getProductId(),
                event.getQuantity()
        );
//        inventoryService.handlePaymentFailed(event, event.getProductId(), event.getQuantity());
    }
}