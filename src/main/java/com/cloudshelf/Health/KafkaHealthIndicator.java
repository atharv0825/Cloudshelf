package com.cloudshelf.Health;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
public class KafkaHealthIndicator implements HealthIndicator {

    @Value("${kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Override
    public Health health() {
        Properties props = new Properties();
        props.put("bootstrap.servers", bootstrapServers);
        props.put("request.timeout.ms", "3000");
        props.put("default.api.timeout.ms", "3000");

        try (AdminClient client = AdminClient.create(props)) {

            ListTopicsResult topics = client.listTopics();
            topics.names().get(); // PING KAFKA

            return Health.up()
                    .withDetail("Kafka", "Connection OK")
                    .withDetail("bootstrap-server", bootstrapServers)
                    .build();

        } catch (Exception e) {
            return Health.down()
                    .withDetail("Kafka", "DOWN")
                    .withDetail("error", e.getMessage())
                    .withDetail("bootstrap-server", bootstrapServers)
                    .build();
        }
    }
}
