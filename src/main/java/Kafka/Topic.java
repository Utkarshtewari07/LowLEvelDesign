package Kafka;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Topic {

    UUID topicId;
    String topicName;
    private final List<Message> messages;


    public Topic(KafkaController kafkaController, String topicName){
        this.messages = new ArrayList<>();
        this.topicName=topicName;
        this.topicId= UUID.randomUUID();
    }


    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public UUID getTopicId() {
        return topicId;
    }

    public void setTopicId(UUID topicId) {
        this.topicId = topicId;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public synchronized void addMessage(Message message) {
        messages.add(message);
    }


}
