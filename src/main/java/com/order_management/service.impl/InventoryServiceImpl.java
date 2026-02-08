package com.order_management.service.impl;

import com.order_management.entity.Inventory;
import com.order_management.repository.InventoryRepository;
import com.order_management.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    /**
     * WHY @Transactional:
     * -------------------
     * Ensures stock reservation is atomic.
     */
    @Transactional
    @Override
    public void reserveStock(Long prodId, Integer quantity) {
        Inventory inventory = inventoryRepository.findByProductId(prodId)
                .orElseThrow(() -> new RuntimeException("Inventory Not Found"));

        // Available stock check
        if(inventory.getAvailableStock() < quantity){
            throw new RuntimeException("Insufficient Stock");
        }

        // Reserve stock
        inventory.setAvailableStock(inventory.getAvailableStock() - quantity);

        inventory.setReservedStock(inventory.getReservedStock() + quantity);
    }

    /**
     * Used during order cancellation or failure
     */
    @Transactional
    @Override
    public void releaseStock(Long prodId, Integer quantity) {
        Inventory inventory = inventoryRepository.findByProductId(prodId)
                .orElseThrow(()-> new RuntimeException("Inventory Not Found"));

        inventory.setAvailableStock(inventory.getAvailableStock() + quantity);

        inventory.setReservedStock(inventory.getReservedStock() - quantity);
    }
}
