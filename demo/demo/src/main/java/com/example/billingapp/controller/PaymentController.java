package com.example.billingapp.controller;

import com.example.billingapp.model.Payment;
import com.example.billingapp.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public Payment create(@RequestBody Payment payment) {
        return service.create(payment);
    }

    @GetMapping
    public List<Payment> getAll() {
        return service.getAll();
    }
}