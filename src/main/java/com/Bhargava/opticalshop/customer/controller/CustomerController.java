
package com.bhargava.opticalshop.customer.controller;

import com.bhargava.opticalshop.auth.service.IAuthService;
import com.bhargava.opticalshop.customer.dto.CustomerCountResponse;
import com.bhargava.opticalshop.customer.dto.CustomerRequest;
import com.bhargava.opticalshop.customer.dto.CustomerResponse;
import com.bhargava.opticalshop.customer.service.ICustomerService;
import com.bhargava.opticalshop.exception.ApiException;
import com.bhargava.opticalshop.exception.BadRequestException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerController.class);

    private final IAuthService authService;
    private final ICustomerService customerService;

    public CustomerController(
            IAuthService authService,
            ICustomerService customerService) {
        this.authService = authService;
        this.customerService = customerService;
    }

    @GetMapping("/count")
    public ResponseEntity<CustomerCountResponse> getCustomerCount(
            Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                throw new UnauthorizedException("Authentication is required");
            }
            return ResponseEntity.ok(
                    new CustomerCountResponse(customerService.countDistinctCustomers())
            );
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Customer count endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to retrieve customer count",
                    exception
            );
        }
    }

    @PostMapping("/create")
    public ResponseEntity<CustomerResponse> createCustomer(
            @RequestBody CustomerRequest request,
            Authentication authentication) {

        try {
            if (request == null
                    || request.getCustomerName() == null
                    || request.getCustomerName().isBlank()
                    || request.getContactNumber() == null
                    || request.getContactNumber().isBlank()) {
                throw new BadRequestException(
                        "Customer name and contact number are required"
                );
            }
            if (authentication == null) {
                throw new UnauthorizedException("Authentication is required");
            }

            String createdBy = authService
                    .getCurrentUser(authentication.getName())
                    .fullName();

            CustomerResponse response =
                    customerService.commitCustomer(request, createdBy);
            return ResponseEntity.ok(response);
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Customer creation endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to create customer",
                    exception
            );
        }
    }
}
