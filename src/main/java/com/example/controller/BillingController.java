package com.example.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.DTO.InvoiceDTO;
import com.example.service.BillingService;
import com.example.service.RazorPayService;

@RestController
@RequestMapping("/api/invoice")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @Autowired
    private RazorPayService razorPayService;

    @PostMapping("/pay")
    public ResponseEntity<InvoiceDTO> payForService(@RequestBody InvoiceDTO dto) {
        return ResponseEntity.ok(billingService.createInvoice(dto)); // ✅ Use InvoiceDTO
    }

    @GetMapping("/history/{email}")
    public ResponseEntity<InvoiceDTO> getHistory(@PathVariable InvoiceDTO email) {
        return ResponseEntity.ok(billingService.createInvoice(email)); // ✅ Method must match service
    }

    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody Double amount) {
        String order = razorPayService.createOrder(amount, "INR", "rcpt-" + System.currentTimeMillis());
        return ResponseEntity.ok(order);
    }
}
