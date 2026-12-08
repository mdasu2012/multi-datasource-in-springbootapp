package com.example.inventory_service.InventoryService.controller;

import com.example.inventory_service.InventoryService.entity.customer.Customer;
import com.example.inventory_service.InventoryService.entity.payment.Payment;
import com.example.inventory_service.InventoryService.service.CustomerService;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api")
public class CustomerController {

   private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(value = "/customers")
    public Customer saveCustomer(@RequestBody Customer customer){
      return   customerService.saveCustomer(customer);
    }

    @PostMapping(value = "/payment")
    public Payment savePayment(@RequestBody Payment payment){
        return   customerService.savePayment(payment);
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers() {

        return customerService.getCustomers();
    }

    @GetMapping("/payments")
    public List<Payment> getPayments() {

        return customerService.getPayments();
    }
}
