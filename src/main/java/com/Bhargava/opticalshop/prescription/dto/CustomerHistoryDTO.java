package com.bhargava.opticalshop.prescription.dto;

import java.util.List;

public class CustomerHistoryDTO {

    private int customerId;
    private String customerName;
    private String createdBy;
    private List<PrescriptionResponseDTO> prescriptions;

    public CustomerHistoryDTO() {
    }

    public CustomerHistoryDTO(
            int customerId,
            String customerName,
            List<PrescriptionResponseDTO> prescriptions) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.prescriptions = prescriptions;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public List<PrescriptionResponseDTO> getPrescriptions() {
        return prescriptions;
    }

    public void setPrescriptions(List<PrescriptionResponseDTO> prescriptions) {
        this.prescriptions = prescriptions;
    }
}
