package com.order_management.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents a customer order.
 */

@Data
@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    // Order ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Customer placing the order
    @Column(nullable = false)
    private String customerName;

    // CREATED / COMPLETED / CANCELLED
    @Column(nullable = false)
    private String status;

    // Order creation time
    private LocalDateTime createdAt;

    // Order contains multiple items
    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItem> items;
}
