package com.example.inventory_service.InventoryService.repository;

import com.example.inventory_service.InventoryService.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

}
