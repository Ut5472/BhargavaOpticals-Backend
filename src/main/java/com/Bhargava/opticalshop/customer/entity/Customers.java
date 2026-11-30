package com.bhargava.opticalshop.customer.entity;

import com.bhargava.opticalshop.prescription.entity.Prescription;
import jakarta.persistence.*;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer")
public class Customers {
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomer_email() {
        return customer_email;
    }

    public void setCustomer_email(String customer_email) {
        this.customer_email = customer_email;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCreated_by() {
        return created_by;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public String getUpdated_by() {
        return updated_by;
    }

    public void setUpdated_by(String updated_by) {
        this.updated_by = updated_by;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private int customerId;
    @Column(name = "customer_name" , nullable = false)
    private String customerName;
    @Column(name = "contact_number", nullable = false, unique = false)
    private String customerNumber;
    @Column(name = "customer_email")
    private String customer_email;
    @Column(name = "address",nullable = true)
    private String address;
    @Column(name = "created_by",nullable = false)
    private String created_by;
    @Column(name = "updated_by",nullable = true)
    private String updated_by;
    @Column(name = "updated_at")
    private LocalDateTime updated_at;
    @Column(name = "created_at")
    private LocalDateTime created_at;

    public List<Prescription> getPrescriptions() {
        return prescriptions;
    }

    public void setPrescriptions(List<Prescription> prescriptions) {
        this.prescriptions = prescriptions;
    }

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Prescription> prescriptions = new ArrayList<>();
}
