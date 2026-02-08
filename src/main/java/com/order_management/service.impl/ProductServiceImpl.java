package com.order_management.service.impl;

import com.order_management.dto.ProductCreateRequest;
import com.order_management.dto.ProductResponse;
import com.order_management.entity.Product;
import com.order_management.repository.ProductRepository;
import com.order_management.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse create(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStatus("ACTIVE");
        product.setCreatedAt(LocalDateTime.now());

        productRepository.save(product);

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStatus()
        );
    }

    @Override
    public ProductResponse getById(Long prodId) {
        Product product = productRepository.findById(prodId)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));


        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStatus()
        );
    }
}
