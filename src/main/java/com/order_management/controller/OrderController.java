package com.order_management.controller;

import com.order_management.dto.OrderCreateRequest;
import com.order_management.dto.OrderResponse;
import com.order_management.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // ================= CREATE ORDER =================
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.createOrder(request));
    }

    // ================= GET ALL =================
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // ================= GET BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // ================= CANCEL ORDER =================
    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancel(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(orderService.cancelOrder(id));
    }

    // ================= SEARCH =================
    @Operation(summary = "Search orders")
    @GetMapping("/search")
    public ResponseEntity<Page<OrderResponse>> search(
            @RequestParam(required = false) String status,
            @ParameterObject Pageable pageable) {

        return ResponseEntity.ok(orderService.search(status, pageable));
    }
}
