package com.example.billingapp.controller;

import com.example.billingapp.model.Invoice;
import com.example.billingapp.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService service;

    @PostMapping
    public Invoice create(@RequestBody Invoice invoice) {
        return service.create(invoice);
    }

    @GetMapping
    public List<Invoice> getAll() {
        return service.getAll();
    }
}