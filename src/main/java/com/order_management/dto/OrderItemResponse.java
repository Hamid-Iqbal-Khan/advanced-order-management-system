package com.order_management.dto;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Represents finalized order item data.
 */


public record OrderItemResponse(
        Long productId,
        String productName,
        Integer quantity,
        Double price
) {}

