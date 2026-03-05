package com.orderflow.order.controller;

import com.orderflow.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public UUID createOrder(@RequestParam("productId") UUID productId,
                            @RequestParam("quantity") Integer quantity) {
        return orderService.createOrder(productId, quantity);
    }
}