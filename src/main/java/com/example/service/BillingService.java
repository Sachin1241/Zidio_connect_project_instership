package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.InvoiceDTO;
import com.example.entity.Invoice;
import com.example.repository.InvoiceRepository;

@Service
public class BillingService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public InvoiceDTO createInvoice(InvoiceDTO dto) {
        Invoice invoice = new Invoice();
        invoice.setUserEmail(dto.getUserEmail());
        invoice.setAmount(dto.getAmount());
        invoice.setPaymentMethod(dto.getPaymentMethod());
        invoice.setStatus(dto.getStatus());
        invoice.setPurchaseDate(dto.getPurchaseDate());
        invoice.setServiceType(dto.getServiceType());

        Invoice savedInvoice = invoiceRepository.save(invoice);
        return toDTO(savedInvoice);
    }

    public List<InvoiceDTO> getInvoicesByUserEmail(String userEmail) {
        List<Invoice> invoices = invoiceRepository.findByUserEmail(userEmail);
        return invoices.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private InvoiceDTO toDTO(Invoice invoice) {
        InvoiceDTO dto = new InvoiceDTO();
        dto.setId(invoice.getId());
        dto.setUserEmail(invoice.getUserEmail());
        dto.setAmount(invoice.getAmount());
        dto.setPaymentMethod(invoice.getPaymentMethod());
        dto.setStatus(invoice.getStatus());
        dto.setPurchaseDate(invoice.getPurchaseDate());
        dto.setServiceType(invoice.getServiceType());
        return dto;
    }
}
