package com.orderflow.common.events;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class PaymentSuccessEvent extends BaseEvent {

    private UUID orderId;

    public PaymentSuccessEvent(UUID orderId) {
        super(UUID.randomUUID());
        this.orderId = orderId;
    }
}
