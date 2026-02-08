package com.order_management.service;

import com.order_management.dto.ProductCreateRequest;
import com.order_management.dto.ProductResponse;

/**
 * WHY THIS INTERFACE EXISTS:
 * -------------------------
 * Defines all product-related business operations.
 * Prevents controller-repository coupling.
 */
public interface ProductService {
    ProductResponse create(ProductCreateRequest request);
    ProductResponse getById(Long prodId);

}
