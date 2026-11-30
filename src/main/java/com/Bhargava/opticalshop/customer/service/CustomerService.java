package com.bhargava.opticalshop.customer.service;

import com.bhargava.opticalshop.customer.dto.CustomerRequest;
import com.bhargava.opticalshop.customer.dto.CustomerResponse;
import com.bhargava.opticalshop.customer.entity.Customers;
import com.bhargava.opticalshop.customer.repository.CustomerRepository;
import com.bhargava.opticalshop.exception.ApiException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.PersistenceException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
@Service
public class CustomerService implements ICustomerService{
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse commitCustomer(CustomerRequest request, String createdBy) {
        try {
            Customers customer = new Customers();
            Optional<Customers> retCustomer =
                    customerRepository.findByCustomerNameAndCustomerNumber(
                            request.getCustomerName(),
                            request.getContactNumber()
                    );
            if (retCustomer.isEmpty()) {
                customer.setCustomerName(request.getCustomerName());
                customer.setCustomerNumber(request.getContactNumber());
                customer.setAddress(request.getAddress());
                customer.setCustomer_email(request.getCustomerEmail());
                LocalDateTime now =
                        LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
                customer.setCreated_at(now);
                customer.setUpdated_at(now);
                customer.setCreated_by(createdBy);
                return returnCustomer(customerRepository.save(customer), "Success");
            }
            return returnCustomer(retCustomer.get(), "Already Exist");
        } catch (ApiException exception) {
            throw exception;
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to access customer data",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to create customer",
                    exception
            );
        }
    }

    @Override
    public long countDistinctCustomers() {
        try {
            return customerRepository.countDistinctCustomers();
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to access customer data",
                    exception
            );
        }
    }

    private CustomerResponse returnCustomer(Customers customer, String status) {
        CustomerResponse customerResponse = new CustomerResponse();
        customerResponse.setStatus(status);
        customerResponse.setAddress(customer.getAddress());
        customerResponse.setEmail(customer.getCustomer_email());
        customerResponse.setContactNumber(customer.getCustomerNumber());
        customerResponse.setCustomerName(customer.getCustomerName());
        customerResponse.setCustomerId(String.valueOf(customer.getCustomerId()));
        customerResponse.setCreatedBy(customer.getCreated_by());
        customerResponse.setCreatedAt(String.valueOf(customer.getCreated_at()));
        return customerResponse;


    }
}
