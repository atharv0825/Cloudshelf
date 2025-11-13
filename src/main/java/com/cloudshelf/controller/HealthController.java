package com.cloudshelf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    @Autowired
    private MongoTemplate mongoTemplate;

    @GetMapping("/mongo")
    public ResponseEntity<String> checkMongoConnection() {
        try {
            mongoTemplate.getDb().listCollectionNames().first();
            return ResponseEntity.ok("MongoDB connection successful!");
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("MongoDB connection failed: " + e.getMessage());
        }
    }

    @GetMapping("/healthcheck")
    public ResponseEntity<String>HealthCheck(){
        return ResponseEntity.ok("Application is running");
    }
}
