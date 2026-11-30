package com.bhargava.opticalshop.prescription.dto;

import java.util.List;

public class PrescriptionHistoryResponse {

    private String contactNumber;
    private List<CustomerHistoryDTO> customers;

    public PrescriptionHistoryResponse() {
    }

    public PrescriptionHistoryResponse(
            String contactNumber,
            List<CustomerHistoryDTO> customers) {
        this.contactNumber = contactNumber;
        this.customers = customers;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public List<CustomerHistoryDTO> getCustomers() {
        return customers;
    }

    public void setCustomers(List<CustomerHistoryDTO> customers) {
        this.customers = customers;
    }
}
