package Kafka;

import java.util.UUID;

public interface IPublisher {

    UUID getPublisherIdd();
    void publish(String topicId, Message message) throws IllegalArgumentException;
}
