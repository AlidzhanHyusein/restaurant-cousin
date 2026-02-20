package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.Customer;
import com.restaurant.Managment.entity.PaymentStatus;
import com.restaurant.Managment.entity.SessionStatus;
import com.restaurant.Managment.entity.TableSession;
import com.restaurant.Managment.exception.InvalidOperationException;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.CustomerRepository;
import com.restaurant.Managment.repository.TableRepository;
import com.restaurant.Managment.service.CustomerService;
import com.restaurant.Managment.service.TableService;
import com.restaurant.Managment.service.TableSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final TableSessionService tableSessionService;


    @Override
    public Customer addCustomerToSession(String customerName, Long sessionId) {

        TableSession session = tableSessionService.getTableSessionById(sessionId);

        if(session.getStatus() == SessionStatus.COMPLETE) {
            throw new ResourceNotFoundException("Масата няма активен статус");
        }

        Customer customer = Customer.builder()
                .name(customerName)
                .tableSession(session)
                .totalAmount(BigDecimal.ZERO)
                .paymentStatus(PaymentStatus.UNPAID)
                .build();

        return customerRepository.save(customer);
    }

    @Override
    public void removeCustomerFromSession(Long customerId, Long sessionId) {

        Customer customer = getCustomerById(customerId);

        if(!customer.getTableSession().getId().equals(sessionId)) {
            throw new InvalidOperationException("Клиентът не принадлежи към тази сесия");
        }

        customerRepository.delete(customer);
    }

    @Override
    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Този клиент не съществува"));
    }

    @Override
    public List<Customer> getAllCustomersInSession(Long sessionId) {
        return customerRepository.findByTableSession_Id(sessionId);
    }

    @Override
    public Customer updateCustomerPaymentStatus(Long customerId, PaymentStatus status) {

        Customer customer = getCustomerById(customerId);
        customer.setPaymentStatus(status);
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomerTotalAmount(Long customerId, BigDecimal totalAmount) {

        Customer customer = getCustomerById(customerId);
        customer.setTotalAmount(totalAmount);
        return customerRepository.save(customer);

    }

    @Override
    public void deleteCustomer(Long customerId) {
        Customer customerToDelete = getCustomerById(customerId);
        customerRepository.delete(customerToDelete);
    }
}
