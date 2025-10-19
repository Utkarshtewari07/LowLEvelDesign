package Kafka;

import java.util.UUID;

public interface ISubscriber {

    UUID getSubscriberId();
    void onMessage(Message message) throws InterruptedException;
}
