package com.orderflow.common.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {
    @NonNull
    private UUID productId;
    @NonNull
    private Integer quantity;
}