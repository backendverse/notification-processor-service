package com.notification.processor.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
@RequiredArgsConstructor
public class MongoConfiguration {

    @Bean
    public MongoClient mongoClient(final ApplicationProperties properties) {
        MongoClientSettings build = MongoClientSettings
                .builder()
                .applyConnectionString(new ConnectionString(properties.getMongoConnectionURI()))
                .applyToSocketSettings(builder -> builder.connectTimeout(5, TimeUnit.SECONDS).readTimeout(5, TimeUnit.SECONDS))
                .applyToClusterSettings(builder -> builder.serverSelectionTimeout(5, TimeUnit.SECONDS))
                .build();

        return MongoClients.create(build);
    }

}
