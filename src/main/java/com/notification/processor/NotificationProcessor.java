package com.notification.processor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationProcessor {

    public static void main(String[] args) {
        SpringApplication.run(NotificationProcessor.class, args);
    }

    void agenda1() {
        // Notification Processor Repo Setup
        // Generic SDK UseCase
        // Ingest - Kafka Consumer Implementation & UseCases
        // Dynamic Notification UseCase Overview - Notification Prioritization, Notification Scheduling
        // DLQ(Dead Letter Queue) - Topic Confusion
    }
}
