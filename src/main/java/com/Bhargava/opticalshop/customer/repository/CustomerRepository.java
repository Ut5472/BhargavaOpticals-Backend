package com.bhargava.opticalshop.customer.repository;

import com.bhargava.opticalshop.customer.entity.Customers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customers, Long> {
    @Query("SELECT COUNT(DISTINCT c.customerId) FROM Customers c")
    long countDistinctCustomers();

    List<Customers> findByCustomerNumber(String customerNumber);
    Optional<Customers> findByCustomerNameAndCustomerNumber(
            String customerName,
            String customerNumber
    );
}
