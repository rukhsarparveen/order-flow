package com.orderflow.order.service;

import com.orderflow.common.events.*;
import com.orderflow.order.model.Order;
import com.orderflow.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public UUID createOrder(UUID productId, Integer quantity) {

        UUID orderId = UUID.randomUUID();

        Order order = Order.builder()
                .id(orderId)
                .productId(productId)
                .quantity(quantity)
                .status("CREATED")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        orderRepository.save(order);

        kafkaTemplate.send("order-events",
                new OrderCreatedEvent(orderId, productId, quantity));

        return orderId;
    }

    @Transactional
    public void handleInventoryReserved(UUID orderId) {

        orderRepository.updateStatus(
                orderId,
                "INVENTORY_RESERVED",
                Instant.now()
        );

        Optional<Order> order = orderRepository.findById(orderId);

        kafkaTemplate.send("payment-events",
                new PaymentRequestEvent(orderId, order.get().getProductId(), order.get().getQuantity()));
    }

    @Transactional
    public void handleInventoryFailed(UUID orderId) {

        orderRepository.updateStatus(
                orderId,
                "FAILED",
                Instant.now()
        );
    }

    @Transactional
    public void handlePaymentSuccess(UUID orderId) {

        orderRepository.updateStatus(
                orderId,
                "COMPLETED",
                Instant.now()
        );
    }

    @Transactional
    public void handlePaymentFailed(UUID orderId) {

        orderRepository.updateStatus(
                orderId,
                "FAILED",
                Instant.now()
        );
    }
}