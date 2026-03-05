package com.orderflow.inventory.controller;

import com.orderflow.inventory.model.Inventory;
import com.orderflow.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryRepository repository;

    @PostMapping("/add")
    public String addStock(
            @RequestParam("productId") UUID productId,
            @RequestParam("quantity") Integer quantity
    ) {
        Inventory inventory = Inventory.builder()
                .productId(productId)
                .available(quantity)
                .reserved(0)
                .build();

        repository.save(inventory);

        return "Stock Added";
    }

    @GetMapping("/{productId}")
    public Inventory getInventory(
            @PathVariable("productId") UUID productId
    ) {
        return repository.findById(productId)
                .orElseThrow();
    }
}