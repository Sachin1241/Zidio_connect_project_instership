// com/example/DTO/PaymentDTO.java
package com.example.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentDTO {

    public Long id;
    public Long userId;
    public Long planId;
    public BigDecimal amount;
    public String currency;
    public String paymentType;   // Keep as String in DTO
    public String paymentStatus; // Keep as String in DTO
    public LocalDateTime paymentDate;
    public String transactionId;

    public PaymentDTO() {}

    public PaymentDTO(Long id, Long userId, Long planId, BigDecimal amount, String currency,
                      String paymentType, String paymentStatus, LocalDateTime paymentDate, String transactionId) {
        this.id = id;
        this.userId = userId;
        this.planId = planId;
        this.amount = amount;
        this.currency = currency;
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
        this.transactionId = transactionId;
    }
}
