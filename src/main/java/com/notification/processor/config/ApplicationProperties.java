package com.notification.processor.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class ApplicationProperties {

    @Value("${kafka.audit.topic}")
    private String auditTopic;

    @Value("${kafka.enrichment.topic}")
    private String enrichmentTopic;

    @Value("${spring.data.mongodb.uri}")
    private String mongoConnectionURI;

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapKafkaServers;
}
