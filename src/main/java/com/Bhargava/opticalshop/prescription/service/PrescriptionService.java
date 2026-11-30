package com.bhargava.opticalshop.prescription.service;

import com.bhargava.opticalshop.prescription.dto.*;
import com.bhargava.opticalshop.customer.entity.Customers;
import com.bhargava.opticalshop.prescription.entity.Prescription;
import com.bhargava.opticalshop.customer.repository.CustomerRepository;
import com.bhargava.opticalshop.prescription.repository.PrescriptionRepository;
import com.bhargava.opticalshop.exception.ApiException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.PersistenceException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PrescriptionService implements IPrescriptionService {
   private final CustomerRepository customerRepository;
   private final PrescriptionRepository prescriptionRepository;
   public PrescriptionService(CustomerRepository customerRepository,PrescriptionRepository prescriptionRepository) {
      this.customerRepository = customerRepository;
      this.prescriptionRepository = prescriptionRepository;
   }

   @Override
   @Transactional(readOnly = true)
   public PrescriptionHistoryResponse getHistoryResponse(PrescriptionHistoryRequest request){
      try {
         List<Customers> customers =
                 customerRepository.findByCustomerNumber(request.getContactNumber());
         return buildCustomerPrescriptionEngagement(customers, request);
      } catch (ApiException exception) {
         throw exception;
      } catch (DataAccessException exception) {
         throw new PersistenceException(
                 "Unable to access prescription history data",
                 exception
         );
      } catch (Exception exception) {
         throw new InternalServerException(
                 "Unable to retrieve prescription history",
                 exception
         );
      }
   }

   @Override
   @Transactional
   public PrescriptionAdditionResponse putCustomerPrescription(
           PrescriptionAdditionRequest request,
           String createdBy
   ){
      try {
         Optional<Customers> customers =
                 customerRepository.findByCustomerNameAndCustomerNumber(
                         request.getCustomerName(),
                         request.getContactNumber()
                 );
         if (customers.isEmpty()) {
            LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
            Customers newCustomer = new Customers();
            newCustomer.setCustomerName(request.getCustomerName());
            newCustomer.setCustomerNumber(request.getContactNumber());
            newCustomer.setCreated_by(createdBy);
            newCustomer.setCreated_at(now);
            newCustomer.setUpdated_at(now);
            Customers customerCreated = customerRepository.save(newCustomer);
            return commitPrescription(customerCreated, request, createdBy);
         }
         return commitPrescription(customers.get(), request, createdBy);
      } catch (ApiException exception) {
         throw exception;
      } catch (DataAccessException exception) {
         throw new PersistenceException(
                 "Unable to save prescription data",
                 exception
         );
      } catch (Exception exception) {
         throw new InternalServerException(
                 "Unable to save prescription",
                 exception
         );
      }
   }

   private PrescriptionAdditionResponse commitPrescription(
           Customers customer,
           PrescriptionAdditionRequest request,
           String createdBy
   ){
      Prescription prescription  = new Prescription();
      prescription.setCustomer(customer);
      prescription.setCreatedBy(createdBy);
      prescription.setPrescriptionType(request.getPrescriptionType());
      prescription.setRightSphere(request.getRightSphere());
      prescription.setRightCylinder(request.getRightCylinder());
      prescription.setRightAxis(request.getRightAxis());
      prescription.setRightAdd(request.getRightAdd());
      prescription.setLeftSphere(request.getLeftSphere());
      prescription.setLeftCylinder(request.getLeftCylinder());
      prescription.setLeftAxis(request.getLeftAxis());
      prescription.setLeftAdd(request.getLeftAdd());
      prescription.setPupillaryDistance(request.getPupillaryDistance());
      prescription.setNotes(request.getNotes());
      LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
      prescription.setTestingTime(
              request.getTestingTime() != null ? request.getTestingTime() : now
      );
      prescription.setCreationTime(now);

      Prescription committedPresc = prescriptionRepository.save(prescription);
      PrescriptionAdditionResponse response = new PrescriptionAdditionResponse();
      response.setMessage((committedPresc.getPrescriptionId()));
      return response;
   }



   private PrescriptionHistoryResponse buildCustomerPrescriptionEngagement(List<Customers> customer,PrescriptionHistoryRequest request) {
      return new PrescriptionHistoryResponse(
              request.getContactNumber().trim(),
              buildCustomersContent(customer)

      );
   }

   private List<CustomerHistoryDTO> buildCustomersContent(List<Customers> customer) {
      List<CustomerHistoryDTO> customerData = new ArrayList<>();
      for(int i=0;i<customer.size();i++){
         Customers cust = customer.get(i);
         CustomerHistoryDTO custHistDTO = new CustomerHistoryDTO();
         custHistDTO.setCustomerId(cust.getCustomerId());
         custHistDTO.setCustomerName(cust.getCustomerName());
         custHistDTO.setCreatedBy(cust.getCreated_by());
         custHistDTO.setPrescriptions(buildCustomerPrescription(cust));
         customerData.add(custHistDTO);
      }
      return customerData;
   }

   private List<PrescriptionResponseDTO> buildCustomerPrescription(Customers cust) {
      List<PrescriptionResponseDTO> prescriptionList = new ArrayList<>();
      List<Prescription> prescL = prescriptionRepository.findByCustomer_CustomerId(cust.getCustomerId());
      for(int i=0;i<prescL.size();i++){
         PrescriptionResponseDTO resp = new PrescriptionResponseDTO();
         Prescription presc = prescL.get(i);
         resp.setPrescriptionId(presc.getPrescriptionId());
         resp.setCreatedBy(presc.getCreatedBy());
         resp.setPrescriptionType(presc.getPrescriptionType());
         resp.setRightSphere(presc.getRightSphere());
         resp.setRightCylinder(presc.getRightCylinder());
         resp.setRightAxis(presc.getRightAxis());
         resp.setRightAdd(presc.getRightAdd());
         resp.setLeftSphere(presc.getLeftSphere());
         resp.setLeftAxis(presc.getLeftAxis());
         resp.setLeftCylinder(presc.getLeftCylinder());
         resp.setLeftAdd(presc.getLeftAdd());
         resp.setPupillaryDistance(presc.getPupillaryDistance());
         resp.setNotes(presc.getNotes());
         resp.setTestingTime(presc.getTestingTime());
         prescriptionList.add(resp);
      }
      return prescriptionList;
   }
}
