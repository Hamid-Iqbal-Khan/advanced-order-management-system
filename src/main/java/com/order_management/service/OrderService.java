package com.order_management.service;

import com.order_management.dto.OrderCreateRequest;
import com.order_management.dto.OrderResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * WHY THIS INTERFACE EXISTS:
 * -------------------------
 * Represents the transactional boundary of the system.
 */
public interface OrderService {
    OrderResponse createOrder(OrderCreateRequest request);

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    OrderResponse cancelOrder(Long id);

    Page<OrderResponse> search(String status, Pageable pageable);
}
