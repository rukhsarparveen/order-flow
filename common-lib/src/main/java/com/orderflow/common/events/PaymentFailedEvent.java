package com.orderflow.common.events;

import lombok.Getter;

import java.util.UUID;

@Getter
public class PaymentFailedEvent extends BaseEvent {

    private UUID orderId;
    private UUID productId;
    private Integer quantity;

    public PaymentFailedEvent(UUID orderId,
                              UUID productId,
                              Integer quantity) {
        super(UUID.randomUUID());
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
    }
}