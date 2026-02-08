package com.order_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents a sellable product.
 * Does NOT contain inventory information.
 */
@Data
@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Product name
    @Column(nullable = false)
    private String name;

    // Current product price
    @Column(nullable = false)
    private Double price;

    // ACTIVE / INACTIVE (soft delete)
    @Column(nullable = false)
    private String status;

    // Audit fields
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
