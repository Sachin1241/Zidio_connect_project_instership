package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "subscription_plans")  // fixed typo
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String currency;
    private Double price;
    private String description;
    private Integer durationInDays;
    private String rozorpayorderId;
    private String rozorPaymentId;

    public SubscriptionPlan() {}

    public SubscriptionPlan(Long id, String name, String currency, String description, Double price,
                            Integer durationInDays, String rozorpayorderId, String rozorPaymentId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.durationInDays = durationInDays;
        this.currency = currency;
        this.rozorPaymentId = rozorPaymentId;
        this.rozorpayorderId = rozorpayorderId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDurationInDays() {
        return durationInDays;
    }

    public void setDurationInDays(Integer durationInDays) {
        this.durationInDays = durationInDays;
    }

    public String getRozorpayorderId() {
        return rozorpayorderId;
    }

    public void setRozorpayorderId(String rozorpayorderId) {
        this.rozorpayorderId = rozorpayorderId;
    }

    public String getRozorPaymentId() {
        return rozorPaymentId;
    }

    public void setRozorPaymentId(String rozorPaymentId) {
        this.rozorPaymentId = rozorPaymentId;
    }

    public String getUserEmail() {
        return "user@example.com"; // You can replace this with actual user data if needed
    }

    public String getPlanName() {
        return this.name;
    }

    public Double getAmount() {
        return this.price;
    }
}
