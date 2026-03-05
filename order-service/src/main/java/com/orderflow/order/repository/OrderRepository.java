package com.orderflow.order.repository;

import com.orderflow.order.model.Order;
import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Order o
        SET o.status = :status,
            o.updatedAt = :updatedAt
        WHERE o.id = :orderId
    """)
    void updateStatus(UUID orderId, String status, Instant updatedAt);
}