package com.order_management.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Safe representation of order details.
 */
public record OrderResponse(
        Long id,
        String customerName,
        String status,
        LocalDateTime createdAt,
        List<OrderItemResponse> items
) {}
