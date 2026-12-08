package com.example.inventory_service.InventoryService.entity.payment;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment {

    @Id
    private Long id;

    private String paymentName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaymentName() {
        return paymentName;
    }

    public void setPaymentName(String paymentName) {
        this.paymentName = paymentName;
    }

    public Payment(Long id, String paymentName) {
        this.id = id;
        this.paymentName = paymentName;
    }

    public Payment() {
    }
}
