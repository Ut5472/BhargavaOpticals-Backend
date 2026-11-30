package com.bhargava.opticalshop.customer.service;

import com.bhargava.opticalshop.customer.dto.CustomerRequest;
import com.bhargava.opticalshop.customer.dto.CustomerResponse;

public interface ICustomerService {
    CustomerResponse commitCustomer(CustomerRequest request, String createdBy);

    long countDistinctCustomers();
}
