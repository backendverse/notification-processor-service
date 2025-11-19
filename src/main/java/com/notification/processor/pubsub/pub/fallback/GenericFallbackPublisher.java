package com.notification.processor.pubsub.pub.fallback;

public interface GenericFallbackPublisher {

    boolean sendNotification(String topic, String message);
}
