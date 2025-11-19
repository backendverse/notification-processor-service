package com.notification.processor.pubsub.pub.publisher;

public interface GenericPublisher {

    void sendDataToEnrichment(Object input);

    void sendDataToAudit(Object input);

    void sendNotification(String topic, String message);
}
