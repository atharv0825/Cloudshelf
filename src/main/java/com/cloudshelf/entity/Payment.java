package com.cloudshelf.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "payments")
public class Payment {
    @Id
    private String id;
    private String userId;
    private String planId;
    private double amount;
    private String transactionId;
    private LocalDateTime paymentDate;
    private String status; // "SUCCESS", "FAILED"
}
