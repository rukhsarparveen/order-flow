package com.orderflow.inventory.service;

import com.orderflow.common.events.*;
import com.orderflow.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public void handleOrderCreated(OrderCreatedEvent event) {

        int updated = inventoryRepository.reserveStock(
                event.getProductId(),
                event.getQuantity()
        );

        if (updated == 0) {
            kafkaTemplate.send("inventory-events",
                    new InventoryFailedEvent(event.getOrderId()));
            return;
        }

        kafkaTemplate.send("inventory-events",
                new InventoryReservedEvent(event.getOrderId()));
    }

    @Transactional
    public void handlePaymentFailed(PaymentFailedEvent event,
                                    UUID productId,
                                    Integer qty) {

        inventoryRepository.releaseStock(productId, qty);
    }

    @Transactional
    public void releaseInventory(UUID productId, Integer qty) {

        inventoryRepository.releaseStock(productId, qty);
    }
}