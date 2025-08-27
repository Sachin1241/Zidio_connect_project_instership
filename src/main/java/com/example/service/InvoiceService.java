package com.example.service;

import com.example.entity.SubscriptionPlan;
import com.example.repository.SubscriptionPlanRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.FontFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvoiceService {

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    public byte[] generateInvoice(Long subscriptionId) throws DocumentException {
        Optional<SubscriptionPlan> optionalPlan = subscriptionPlanRepository.findById(subscriptionId);
        if (!optionalPlan.isPresent()) {
            throw new IllegalArgumentException("Invalid Subscription ID: " + subscriptionId);
        }

        SubscriptionPlan plan = optionalPlan.get();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, baos);
            document.open();

            document.addTitle("Zidio_Connection_Invoice");

            document.add(new Paragraph("INVOICE", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20)));
            document.add(new Paragraph("Invoice Number: ZIDIO-" + UUID.randomUUID()));
            document.add(new Paragraph("Issued Date: " + LocalDate.now()));
            document.add(new Paragraph("Email: " + plan.getUserEmail())); // Ensure this getter exists
            document.add(new Paragraph("Subscription Plan: " + plan.getPlanName())); // Ensure this getter exists
            document.add(new Paragraph("Amount: ₹" + plan.getAmount()));

        } catch (DocumentException e) {
            throw new RuntimeException("Error while generating invoice PDF", e);
        } finally {
            document.close();
        }

        return baos.toByteArray();
    }
}
