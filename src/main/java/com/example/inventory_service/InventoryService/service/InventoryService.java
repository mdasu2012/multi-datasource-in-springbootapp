package com.example.inventory_service.InventoryService.service;

import com.example.inventory_service.InventoryService.entity.Inventory;
import com.example.inventory_service.InventoryService.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

//@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }


    public String addProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return  "PRODUCT ADDED";
    }

    public Inventory checkStock(Long productId) {
        Optional<Inventory> inv = inventoryRepository.findById(productId);

        return inv.get();
    }
}
