package com.orderflow.common.events;

import lombok.*;

import java.util.UUID;

@Data
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent extends BaseEvent {

    private UUID orderId;
    private UUID productId;
    private Integer quantity;
}