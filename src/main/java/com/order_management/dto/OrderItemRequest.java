package com.order_management.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents a single product inside an order request.
 */
@Data
@AllArgsConstructor
public class OrderItemRequest {

    @NotNull
    private Long productId;

    @Positive(message = "Quantity must be greater than zero")
    private Integer quantity;

}

