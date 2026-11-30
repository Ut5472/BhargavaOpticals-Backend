package com.bhargava.opticalshop.prescription.controller;


import com.bhargava.opticalshop.auth.service.IAuthService;
import com.bhargava.opticalshop.prescription.dto.PrescriptionAdditionRequest;
import com.bhargava.opticalshop.prescription.dto.PrescriptionAdditionResponse;
import com.bhargava.opticalshop.prescription.dto.PrescriptionHistoryRequest;
import com.bhargava.opticalshop.prescription.dto.PrescriptionHistoryResponse;
import com.bhargava.opticalshop.prescription.service.IPrescriptionService;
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
@RequestMapping("/api/prescription")
public class PrescriptionController {

    private static final Logger log =  LoggerFactory.getLogger(PrescriptionController.class);

    private final IPrescriptionService prescriptionService;
    private final IAuthService authService;

    public PrescriptionController(
            IPrescriptionService prescriptionService,
            IAuthService authService
    ) {
        this.prescriptionService = prescriptionService;
        this.authService = authService;
    }

    @PostMapping("/customer-history")
    public ResponseEntity<PrescriptionHistoryResponse> getCustomerRecord(
            @RequestBody PrescriptionHistoryRequest phr,
            Authentication authentication
    ) {
        try {
            if (phr == null
                    || phr.getContactNumber() == null
                    || phr.getContactNumber().isBlank()) {
                throw new BadRequestException("Contact number is required");
            }
            if (authentication == null) {
                throw new UnauthorizedException("Authentication is required");
            }

            PrescriptionHistoryRequest request =
                    new PrescriptionHistoryRequest();
            request.setContactNumber(phr.getContactNumber());
            PrescriptionHistoryResponse response =
                    prescriptionService.getHistoryResponse(request);
            return ResponseEntity.ok(response);
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Customer history endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to retrieve customer history",
                    exception
            );
        }
    }

    @PostMapping("/add-prescription")
    public ResponseEntity<PrescriptionAdditionResponse> putCustomerPrescription(
            @RequestBody PrescriptionAdditionRequest inp,
            Authentication authentication
    ) {
        try {
            if (inp == null
                    || inp.getCustomerName() == null
                    || inp.getCustomerName().isBlank()
                    || inp.getContactNumber() == null
                    || inp.getContactNumber().isBlank()) {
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
            PrescriptionAdditionResponse response =
                    prescriptionService.putCustomerPrescription(inp, createdBy);
            return ResponseEntity.ok(response);
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Prescription creation endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to save prescription",
                    exception
            );
        }
    }
}
