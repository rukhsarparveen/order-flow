package com.orderflow.common.events;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class PaymentRequestEvent extends BaseEvent {
    private UUID orderId;
    private UUID productId;
    private Integer quantity;

    public PaymentRequestEvent(UUID orderId,
                              UUID productId,
                              Integer quantity) {
        super(UUID.randomUUID());
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
    }
}
