package com.example.inventory_service.InventoryService.repository.payment;

import com.example.inventory_service.InventoryService.entity.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
