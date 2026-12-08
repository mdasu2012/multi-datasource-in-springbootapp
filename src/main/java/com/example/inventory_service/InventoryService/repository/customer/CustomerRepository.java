package com.example.inventory_service.InventoryService.repository.customer;

import com.example.inventory_service.InventoryService.entity.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
