package Kafka;

public class TopicPublisherController {
    private final Topic topic; //We could have used TopicPublisher also directly
    private final IPublisher publisher;
    public TopicPublisherController(Topic topic, IPublisher publisher) {
        this.topic = topic;
        this.publisher = publisher;
    }
    // Synchronized publish method ensures thread-safe publishing for this topic.
    public synchronized void publish(Message message, KafkaController controller) {
        controller.publish(publisher, topic.getTopicId().toString(), message);
        System.out.println("Publisher " + publisher.getPublisherIdd() + " published to topic " + topic.getTopicName());
    }
}
