package com.orderflow.inventory.listener;

import com.orderflow.common.events.*;
import com.orderflow.inventory.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventListener {

    private final InventoryService inventoryService;
    private final IdempotencyService idempotencyService;

    @KafkaListener(
            topics = "order-events",
            groupId = "inventory-group",
            concurrency = "3"
    )
    public void listen(OrderCreatedEvent event) {

        if (idempotencyService.isDuplicate(event.getEventId())) {
            return;
        }

        inventoryService.handleOrderCreated(event);
    }
}