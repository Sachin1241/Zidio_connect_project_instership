package com.example.DTO;

import java.time.LocalDateTime;

import com.example.Enum.PaymentStatus;
import com.example.Enum.PaymentType;
import com.example.Enum.ServiceType;

public class InvoiceDTO {

    private Long id;
    private String userEmail;
    private ServiceType serviceType;
    private Double amount;
    private LocalDateTime purchaseDate = LocalDateTime.now();
    private PaymentType paymentMethod;
    private PaymentStatus status;

    // Default constructor
    public InvoiceDTO() {}

    // Parameterized constructor
    public InvoiceDTO(
            Long id,
            String userEmail,
            ServiceType serviceType,
            Double amount,
            LocalDateTime purchaseDate,
            PaymentType paymentMethod,
            PaymentStatus status) {
        this.id = id;
        this.userEmail = userEmail;
        this.serviceType = serviceType;
        this.amount = amount;
        this.purchaseDate = purchaseDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }
    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }
    public void setPurchaseDate(LocalDateTime purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public PaymentType getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(PaymentType paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentStatus getStatus() {
        return status;
    }
    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
