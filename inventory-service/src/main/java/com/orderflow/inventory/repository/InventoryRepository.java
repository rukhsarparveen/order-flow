package com.orderflow.inventory.repository;

import com.orderflow.inventory.model.Inventory;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface InventoryRepository extends JpaRepository<Inventory, UUID> {

    @Modifying
    @Transactional
    @Query(value = """
        UPDATE inventory
        SET available = available - :qty,
            reserved = reserved + :qty
        WHERE product_id = :productId
        AND available >= :qty
    """, nativeQuery = true)
    int reserveStock(@Param("productId") UUID productId,
                     @Param("qty") Integer qty);

    @Modifying
    @Transactional
    @Query(value = """
        UPDATE inventory
        SET available = available + :qty,
            reserved = reserved - :qty
        WHERE product_id = :productId
    """, nativeQuery = true)
    void releaseStock(@Param("productId") UUID productId,
                      @Param("qty") Integer qty);
}