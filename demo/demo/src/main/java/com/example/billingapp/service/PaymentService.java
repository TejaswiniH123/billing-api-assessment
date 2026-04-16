package com.example.billingapp.service;

import com.example.billingapp.model.*;
import com.example.billingapp.model.enums.InvoiceStatus;
import com.example.billingapp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final InvoiceRepository invoiceRepo;

    public Payment create(Payment payment) {

        if (payment.getPaymentDate().isAfter(LocalDate.now())) {
            throw new RuntimeException("Payment date cannot be future");
        }

        Invoice invoice = invoiceRepo.findById(payment.getInvoice().getId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        List<Payment> payments = paymentRepo.findByInvoiceId(invoice.getId());

        double totalPaid = payments.stream().mapToDouble(Payment::getAmount).sum();

        if (totalPaid + payment.getAmount() > invoice.getAmount()) {
            throw new RuntimeException("Overpayment not allowed");
        }

        Payment saved = paymentRepo.save(payment);

        double newTotal = totalPaid + payment.getAmount();

        if (newTotal == invoice.getAmount()) {
            invoice.setStatus(InvoiceStatus.PAID);
        } else {
            invoice.setStatus(InvoiceStatus.PARTIALLY_PAID);
        }

        invoiceRepo.save(invoice);

        return saved;
    }

    public List<Payment> getAll() {
        return paymentRepo.findAll();
    }
}