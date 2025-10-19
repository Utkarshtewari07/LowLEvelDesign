package Kafka;

import java.util.List;
import java.util.UUID;

public class Subscriber implements ISubscriber {

    String subscriberName;
    UUID subscriberId;
    KafkaController kafkaController;

    public Subscriber(KafkaController kafkaController, String subscriberName){
        this.subscriberId = UUID.randomUUID();
        this.kafkaController =kafkaController;
        this.subscriberName= subscriberName;
    }

    public UUID getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(UUID subscriberId) {
        this.subscriberId = subscriberId;
    }

    public KafkaController getKafkaController() {
        return kafkaController;
    }

    public void setKafkaController(KafkaController kafkaController) {
        this.kafkaController = kafkaController;
    }

    @Override
    public void onMessage(Message message) throws InterruptedException {
        // Processing the received message.
        System.out.println("Subscriber " + subscriberId + " received: " + message.getData());
        // Simulate processing delay if desired
        Thread.sleep(500);
    }
}
