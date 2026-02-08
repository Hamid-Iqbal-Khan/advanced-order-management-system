package com.order_management.mapper;

import com.order_management.dto.OrderResponse;
import com.order_management.dto.OrderItemResponse;
import com.order_management.entity.Order;
import com.order_management.entity.OrderItem;

import java.util.List;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Converts Entity → DTO.
 * Keeps service layer clean.
 * Prevents entity leakage to API layer.
 */
public class OrderMapper {

    // Convert Order entity to API response
    public static OrderResponse toResponse(Order order) {

        List<OrderItemResponse> items = order.getItems()
                .stream()
                .map(OrderMapper::mapItem)
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getStatus(),
                order.getCreatedAt(),
                items
        );
    }

    // Convert OrderItem entity
    private static OrderItemResponse mapItem(OrderItem item) {
        return new OrderItemResponse(
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getPrice()
        );
    }
}

