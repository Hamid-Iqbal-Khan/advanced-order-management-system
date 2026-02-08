package com.order_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.*;

import java.time.LocalDateTime;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Controls stock levels and concurrency.
 */
@Data
@Entity
@Table(name = "inventory")
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One inventory per product
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    // Stock available for sale
    @Column(nullable = false)
    private Integer availableStock;

    // Stock reserved during order placement
    @Column(nullable = false)
    private Integer reservedStock;

    // Optimistic locking version
    @Version
    private Integer version;

    // Audit
    private LocalDateTime updatedAt;
}

