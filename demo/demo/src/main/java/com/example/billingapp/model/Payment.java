package com.example.billingapp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Invoice invoice;

    private LocalDate paymentDate;

    private Double amount;

    private String paymentMethod;

    @Column(unique = true)
    private String transactionNumber;

    private LocalDateTime createdAt = LocalDateTime.now();
}