package com.example.inventory_service.InventoryService.service;

import com.example.inventory_service.InventoryService.entity.customer.Customer;
import com.example.inventory_service.InventoryService.entity.payment.Payment;
import com.example.inventory_service.InventoryService.repository.customer.CustomerRepository;
import com.example.inventory_service.InventoryService.repository.payment.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private  final CustomerRepository customerRepository;

    private final PaymentRepository paymentRepository;


    public CustomerService(CustomerRepository customerRepository, PaymentRepository paymentRepository) {
        this.customerRepository = customerRepository;
        this.paymentRepository = paymentRepository;
    }

    @Transactional(transactionManager = "customerTransactionManager")
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Transactional(transactionManager = "paymentTransactionManager")
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    @Transactional(transactionManager = "customerTransactionManager", readOnly = true)
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Transactional(transactionManager = "paymentTransactionManager", readOnly = true)
    public List<Payment> getPayments() {
        return paymentRepository.findAll();
    }
}
