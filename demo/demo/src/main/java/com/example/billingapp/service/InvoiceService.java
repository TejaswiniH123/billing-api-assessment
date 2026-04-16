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
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final CustomerRepository customerRepo;
    private final PaymentRepository paymentRepo;

    public Invoice create(Invoice invoice) {

        if (invoice.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }

        if (invoice.getDueDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Due date must be future");
        }

        Customer customer = customerRepo.findById(invoice.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        invoice.setCustomer(customer);
        invoice.setStatus(InvoiceStatus.PENDING);

        return invoiceRepo.save(invoice);
    }

    public List<Invoice> getAll() {
        return invoiceRepo.findAll();
    }
}