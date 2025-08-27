// com/example/service/PaymentService.java
package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.PaymentDTO;
import com.example.Enum.PaymentStatus;
import com.example.Enum.PaymentType;
import com.example.entity.Payment;
import com.example.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public PaymentDTO makePayment(PaymentDTO dto) {
        Payment pay = new Payment();
     
        pay.setId(dto.id);
        pay.setUserId(dto.userId);
        pay.setPlanId(dto.planId);
        pay.setAmount(dto.amount);
        pay.setCurrency(dto.currency);
        pay.setTransactionId(dto.transactionId);
        pay.setPaymentType(PaymentType.valueOf(dto.paymentType));
        pay.setPaymentStatus(PaymentStatus.valueOf(dto.paymentStatus));
        pay.setPaymentDate(dto.paymentDate);
        pay.setPaymentDateTime(dto.paymentDate);

        Payment saved = paymentRepository.save(pay);

        dto.id = saved.getId();
        dto.paymentDate = saved.getPaymentDate();
        dto.paymentStatus = saved.getPaymentStatus().name();

        return dto;
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream().map(p -> {
            PaymentDTO dto = new PaymentDTO();
            dto.id = p.getId();
            dto.userId = p.getUserId();
            dto.planId = p.getPlanId();
            dto.amount = p.getAmount();
            dto.currency = p.getCurrency();
            dto.transactionId = p.getTransactionId();
            dto.paymentStatus = p.getPaymentStatus().name();
            dto.paymentType = p.getPaymentType().name();
            dto.paymentDate = p.getPaymentDate();
            return dto;
        }).collect(Collectors.toList());
    }
}
