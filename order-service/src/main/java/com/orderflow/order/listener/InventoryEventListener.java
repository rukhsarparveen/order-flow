package com.orderflow.order.listener;

import com.orderflow.common.events.*;
import com.orderflow.order.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventListener {

    private final OrderService orderService;
    private final IdempotencyService idempotencyService;

    @KafkaListener(topics = "inventory-events",
            groupId = "order-group",
            concurrency = "3")
    public void listen(Object event) {

        if (event instanceof InventoryReservedEvent e) {

            if (idempotencyService.isDuplicate(e.getEventId())) return;

            orderService.handleInventoryReserved(e.getOrderId());
        }

        if (event instanceof InventoryFailedEvent e) {

            if (idempotencyService.isDuplicate(e.getEventId())) return;

            orderService.handleInventoryFailed(e.getOrderId());
        }
    }
}