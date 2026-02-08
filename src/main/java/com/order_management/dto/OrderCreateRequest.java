package com.order_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents an order request from client.
 * Validates order structure before processing.
 */
@Data
@AllArgsConstructor
public class OrderCreateRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotEmpty(message = "Order must contain at least one item")
    private List<OrderItemRequest> items;

    // getters & setters
}
