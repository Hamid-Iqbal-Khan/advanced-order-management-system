package com.order_management.service.impl;

import com.order_management.dto.OrderCreateRequest;
import com.order_management.dto.OrderItemRequest;
import com.order_management.dto.OrderResponse;
import com.order_management.entity.Inventory;
import com.order_management.entity.Order;
import com.order_management.entity.OrderItem;
import com.order_management.entity.Product;
import com.order_management.mapper.OrderMapper;
import com.order_management.repository.InventoryRepository;
import com.order_management.repository.OrderRepository;
import com.order_management.repository.ProductRepository;
import com.order_management.service.OrderService;
import com.order_management.specification.OrderSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    // ================= CREATE ORDER =================
    @Override
    public OrderResponse createOrder(OrderCreateRequest request) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setStatus("CREATED");
        order.setCreatedAt(LocalDateTime.now());

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            Inventory inventory = inventoryRepository.findByProductId(product.getId())
                    .orElseThrow(() -> new RuntimeException("Inventory not found"));

            if (inventory.getAvailableStock() < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            inventory.setAvailableStock(
                    inventory.getAvailableStock() - itemReq.getQuantity());
            inventory.setReservedStock(
                    inventory.getReservedStock() + itemReq.getQuantity());
            inventory.setUpdatedAt(LocalDateTime.now());

            inventoryRepository.save(inventory); // 🔥 REQUIRED

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(product.getPrice());

            items.add(item);
        }

        order.setItems(items);
        orderRepository.save(order);

        return OrderMapper.toResponse(order);
    }


    // ================= GET ALL =================
    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    // ================= GET BY ID =================
    @Override
    public OrderResponse getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(OrderMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // ================= CANCEL ORDER =================
    @Override
    public OrderResponse cancelOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("Order already cancelled");
        }

        // Rollback inventory
        for (OrderItem item : order.getItems()) {

            Inventory inventory = inventoryRepository
                    .findByProductId(item.getProduct().getId())
                    .orElseThrow();

            inventory.setAvailableStock(
                    inventory.getAvailableStock() + item.getQuantity());
            inventory.setReservedStock(
                    inventory.getReservedStock() - item.getQuantity());
            inventory.setUpdatedAt(LocalDateTime.now());
        }

        order.setStatus("CANCELLED");

        return OrderMapper.toResponse(order);
    }

    // ================= SEARCH =================
    @Override
    public Page<OrderResponse> search(String status, Pageable pageable) {

        Specification<Order> spec =
                OrderSpecification.search(status);

        return orderRepository.findAll(spec, pageable)
                .map(OrderMapper::toResponse);
    }
}
