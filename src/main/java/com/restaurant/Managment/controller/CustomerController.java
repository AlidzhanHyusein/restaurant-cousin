package com.restaurant.Managment.controller;

import com.restaurant.Managment.entity.Customer;
import com.restaurant.Managment.entity.PaymentStatus;
import com.restaurant.Managment.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id){
        Customer customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<Customer>> getCustomersBySessionId(@PathVariable Long sessionId){
        List<Customer> customerList = customerService.getAllCustomersInSession(sessionId);
        return ResponseEntity.ok(customerList);
    }

    @PostMapping("/session/{sessionId}")
    public ResponseEntity<Customer> addCustomerToSession(@PathVariable Long sessionId, @RequestParam String name){
        Customer customer1 = customerService.addCustomerToSession(name,sessionId);
        return ResponseEntity.ok(customer1);
    }

    @PutMapping("/{id}/payment-status")
    public ResponseEntity<Customer> updatePaymentStatus(@PathVariable Long id, @RequestParam PaymentStatus status){
        Customer customer = customerService.updateCustomerPaymentStatus(id,status);
        return ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}/total")
    public ResponseEntity<Customer> updateCustomerTotal(
            @PathVariable Long id,
            @RequestBody BigDecimal totalAmount
    ){
        Customer customer = customerService.updateCustomerTotalAmount(id, totalAmount);
        return ResponseEntity.ok(customer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
