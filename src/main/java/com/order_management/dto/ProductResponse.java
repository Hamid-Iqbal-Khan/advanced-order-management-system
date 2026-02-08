package com.order_management.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Defines what product data is safe to expose externally.
 */
@Data
@AllArgsConstructor
public class ProductResponse {

    private Long id;
    private String name;
    private Double price;
    private String status;

}

