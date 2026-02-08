package com.order_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Accepts input when creating a product.
 * Ensures invalid products never enter the system.
 */
@Data
@AllArgsConstructor
public class ProductCreateRequest {

    // Product name must exist
    @NotBlank(message = "Product name is required")
    private String name;

    // Price must be positive
    @NotNull
    @Positive(message = "Price must be greater than zero")
    private Double price;

}
