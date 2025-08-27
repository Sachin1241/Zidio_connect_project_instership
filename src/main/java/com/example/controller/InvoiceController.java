package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.service.InvoiceService;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping("/download/{subscriptionId}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long subscriptionId) throws Exception {
        byte[] pdfData = invoiceService.generateInvoice(subscriptionId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Invoice_" + subscriptionId + ".pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(pdfData);
    }
}
