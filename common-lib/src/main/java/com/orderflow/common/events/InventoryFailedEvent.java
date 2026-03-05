package com.orderflow.common.events;

import lombok.Getter;

import java.util.UUID;

@Getter
public class InventoryFailedEvent extends BaseEvent {
    private UUID orderId;
    public InventoryFailedEvent(UUID orderId) {
        super(UUID.randomUUID());
        this.orderId = orderId;
    }
}
