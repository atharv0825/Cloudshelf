package com.cloudshelf.Health;

import com.mongodb.MongoException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;

public class MongoHealthIndicator implements HealthIndicator {

    @Autowired
    private MongoClient mongoClient;

    @Override
    public Health health() {
        try{
            MongoDatabase db = mongoClient.getDatabase("CloudSearch_online");

            Document ping = db.runCommand(new Document("ping", 1));

            if (ping.containsKey("ok") && ping.getDouble("ok") == 1.0) {
                return Health.up()
                        .withDetail("service", "MongoDB Atlas")
                        .withDetail("status", "Connected")
                        .withDetail("message", "MongoDB Atlas ping successful")
                        .build();
            } else {
                return Health.down()
                        .withDetail("service", "MongoDB Atlas")
                        .withDetail("status", "Ping Failed")
                        .build();
            }
        } catch (Exception e) {
            return Health.down()
                    .withDetail("service", "MongoDB Atlas")
                    .withDetail("error", e.getMessage())
                    .build();
        }
    }
}
