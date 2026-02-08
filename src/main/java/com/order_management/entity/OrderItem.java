package com.order_management.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents a single product inside an order.
 */

@Data
@Entity
@Table(name = "order_items")
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Parent order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Ordered product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Quantity ordered
    @Column(nullable = false)
    private Integer quantity;

    // Price snapshot at order time
    @Column(nullable = false)
    private Double price;
}
