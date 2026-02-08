package com.order_management.service;

/**
 * WHY THIS INTERFACE EXISTS:
 * -------------------------
 * Handles stock reservation and release logic.
 * Isolated because inventory is concurrency-sensitive.
 */
public interface InventoryService {

    void reserveStock(Long prodId, Integer quantity);
    void releaseStock(Long prodId, Integer quantity);
}
