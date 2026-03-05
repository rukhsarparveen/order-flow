package com.orderflow.common.events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class InventoryReservedEvent extends BaseEvent {
    private UUID orderId;
    public InventoryReservedEvent(UUID orderId) {
        super(UUID.randomUUID());
        this.orderId = orderId;
    }
}