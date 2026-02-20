package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.Customer;
import com.restaurant.Managment.entity.PaymentStatus;

import java.math.BigDecimal;
import java.util.List;

public interface CustomerService {

    Customer addCustomerToSession(String customerName,Long sessionId);

    void removeCustomerFromSession(Long customerId,Long sessionId);

    Customer getCustomerById(Long id);

    List<Customer> getAllCustomersInSession(Long sessionId);

    Customer updateCustomerPaymentStatus(Long customerId, PaymentStatus status);

    Customer updateCustomerTotalAmount(Long customerId, BigDecimal totalAmount);

    void deleteCustomer(Long customerId);

}
