package com.bhargava.opticalshop.prescription.service;

import com.bhargava.opticalshop.prescription.dto.*;

public interface IPrescriptionService {
    PrescriptionHistoryResponse getHistoryResponse(PrescriptionHistoryRequest request);
    PrescriptionAdditionResponse putCustomerPrescription(
            PrescriptionAdditionRequest request,
            String createdBy
    );
}
