package Kafka;

import java.util.List;
import java.util.UUID;

public class Publisher implements IPublisher {

    String publisherName;
    UUID publisherId;
    KafkaController kafkaController;

    public Publisher(KafkaController kafkaController, String publisherName){
        this.publisherId = UUID.randomUUID();
        this.kafkaController = kafkaController;
        this.publisherName=publisherName;
    }

    public UUID getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(UUID publisherId) {
        this.publisherId = publisherId;
    }

    public KafkaController getKafkaController() {
        return kafkaController;
    }

    public void setKafkaController(KafkaController kafkaController) {
        this.kafkaController = kafkaController;
    }

    @Override
    public void publish(String topicId, Message message) throws IllegalArgumentException {
        kafkaController.publish(this, topicId, message);
        System.out.println("Publisher " + publisherId + " published: " + message.getData() + " to topic " + topicId);
    }
}
