package com.bhargava.opticalshop.prescription.entity;

import com.bhargava.opticalshop.customer.entity.Customers;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prescription_id")
    private Long prescriptionId;

    // Relationship with Customer
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customers customer;

    @Column(name = "prescription_type", nullable = false)
    private String prescriptionType;

    // Right Eye
    @Column(name = "right_sphere", precision = 5, scale = 2)
    private BigDecimal rightSphere;

    @Column(name = "right_cylinder", precision = 5, scale = 2)
    private BigDecimal rightCylinder;

    @Column(name = "right_axis")
    private Integer rightAxis;

    @Column(name = "right_add", precision = 5, scale = 2)
    private BigDecimal rightAdd;

    // Left Eye
    @Column(name = "left_sphere", precision = 5, scale = 2)
    private BigDecimal leftSphere;

    @Column(name = "left_cylinder", precision = 5, scale = 2)
    private BigDecimal leftCylinder;

    @Column(name = "left_axis")
    private Integer leftAxis;

    @Column(name = "left_add", precision = 5, scale = 2)
    private BigDecimal leftAdd;

    // Pupillary Distance
    @Column(name = "pupillary_distance", precision = 5, scale = 2)
    private BigDecimal pupillaryDistance;

    @Column(name = "notes", length = 500)
    private String notes;

    @Column(name = "tested_at")
    private LocalDateTime testingTime;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime creationTime;

    @Column(name = "created_by")
    private String createdBy;


    // Getters and Setters

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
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

    public Integer getRightAxis() {
        return rightAxis;
    }

    public void setRightAxis(Integer rightAxis) {
        this.rightAxis = rightAxis;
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

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(LocalDateTime creationTime) {
        this.creationTime = creationTime;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}