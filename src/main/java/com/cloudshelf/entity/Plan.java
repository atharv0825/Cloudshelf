package com.cloudshelf.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "plans")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Plan {
    @Id
    private String id;
    private String planName; // "Basic", "Pro" , "Free"
    private long maxStorage; // bytes
    private double pricePerMonth;
    private List<String> features; // e.g., ["AI Summary", "Unlimited Tags"]
}
