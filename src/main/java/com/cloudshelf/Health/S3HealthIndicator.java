package com.cloudshelf.Health;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.S3Exception;

@Component
public class S3HealthIndicator implements HealthIndicator {

    @Autowired
    private S3Client s3Client;
    @Override
    public Health health() {
        try {
            s3Client.listBuckets();

            return Health.up()
                    .withDetail("service", "AWS S3")
                    .withDetail("status", "Connected")
                    .withDetail("message", "S3 is reachable and credentials are valid")
                    .build();

        } catch (S3Exception e) {

            return Health.down()
                    .withDetail("service", "AWS S3")
                    .withDetail("status", "Error")
                    .withDetail("error", e.awsErrorDetails().errorMessage())
                    .build();

        } catch (Exception e) {

            return Health.down()
                    .withDetail("service", "AWS S3")
                    .withDetail("error", e.getMessage())
                    .build();
        }
    }
}
