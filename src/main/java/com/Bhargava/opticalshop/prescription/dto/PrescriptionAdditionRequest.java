package com.bhargava.opticalshop.prescription.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PrescriptionAdditionRequest {
    public Integer getRightAxis() {
        return rightAxis;
    }

    public void setRightAxis(Integer rightAxis) {
        this.rightAxis = rightAxis;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public String getPrescriptionType() {
        return prescriptionType;
    }

    public void setPrescriptionType(String prescriptionType) {
        this.prescriptionType = prescriptionType;
    }

    public BigDecimal getRightSphere() {
        return rightSphere;
    }

    public void setRightSphere(BigDecimal rightSphere) {
        this.rightSphere = rightSphere;
    }

    public BigDecimal getRightCylinder() {
        return rightCylinder;
    }

    public void setRightCylinder(BigDecimal rightCylinder) {
        this.rightCylinder = rightCylinder;
    }

    public BigDecimal getRightAdd() {
        return rightAdd;
    }

    public void setRightAdd(BigDecimal rightAdd) {
        this.rightAdd = rightAdd;
    }

    public BigDecimal getLeftSphere() {
        return leftSphere;
    }

    public void setLeftSphere(BigDecimal leftSphere) {
        this.leftSphere = leftSphere;
    }

    public BigDecimal getLeftCylinder() {
        return leftCylinder;
    }

    public void setLeftCylinder(BigDecimal leftCylinder) {
        this.leftCylinder = leftCylinder;
    }

    public Integer getLeftAxis() {
        return leftAxis;
    }

    public void setLeftAxis(Integer leftAxis) {
        this.leftAxis = leftAxis;
    }

    public BigDecimal getLeftAdd() {
        return leftAdd;
    }

    public void setLeftAdd(BigDecimal leftAdd) {
        this.leftAdd = leftAdd;
    }

    public BigDecimal getPupillaryDistance() {
        return pupillaryDistance;
    }

    public void setPupillaryDistance(BigDecimal pupillaryDistance) {
        this.pupillaryDistance = pupillaryDistance;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getTestingTime() {
        return testingTime;
    }

    public void setTestingTime(LocalDateTime testingTime) {
        this.testingTime = testingTime;
    }

    private String contactNumber;
    private String customerName;
    private Long prescriptionId;
    private String prescriptionType;

    private BigDecimal rightSphere;
    private BigDecimal rightCylinder;
    private Integer rightAxis;
    private BigDecimal rightAdd;

    private BigDecimal leftSphere;

    private BigDecimal leftCylinder;
    private Integer leftAxis;
    private BigDecimal leftAdd;

    private BigDecimal pupillaryDistance;

    private String notes;
    private LocalDateTime testingTime;
}
