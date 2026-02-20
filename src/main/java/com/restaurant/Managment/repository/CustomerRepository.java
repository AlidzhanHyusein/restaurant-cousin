package com.restaurant.Managment.repository;

import com.restaurant.Managment.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByTableSession_Id(Long tableSessionId);
}
