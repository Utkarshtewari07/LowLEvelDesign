package Kafka;

public class MainClass {
    public static void main(String[] args) {
        KafkaController kafkaController = new KafkaController();
        // Create topics.
        Topic topic1 = kafkaController.createTopic("Topic1");
        Topic topic2 = kafkaController.createTopic("Topic2");

        // Create subscribers.
        ISubscriber subscriber1 = new Subscriber(kafkaController,"Subscriber1");
        ISubscriber subscriber2 = new Subscriber(kafkaController,"Subscriber2");
        ISubscriber subscriber3 = new Subscriber(kafkaController, "Subscriber3");
        // Subscribe: subscriber1 subscribes to both topics,
        // subscriber2 subscribes to topic1, and subscriber3 subscribes to topic2.
        kafkaController.subscribe(subscriber1, topic1.getTopicId().toString());
        kafkaController.subscribe(subscriber1, topic2.getTopicId().toString());
        kafkaController.subscribe(subscriber2, topic1.getTopicId().toString());
        kafkaController.subscribe(subscriber3, topic2.getTopicId().toString());
        // Create publishers.
        IPublisher publisher1 = new Publisher(kafkaController,"Publisher1" );
        IPublisher publisher2 = new Publisher(kafkaController,"Publisher2");
        // Publish some messages.
        publisher1.publish(topic1.getTopicId().toString(), new Message("Message m1"));
        publisher1.publish(topic1.getTopicId().toString(), new Message("Message m2"));
        publisher2.publish(topic2.getTopicId().toString(), new Message("Message m3"));

        // Allow time for subscribers to process messages.
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        publisher2.publish(topic2.getTopicId().toString(), new Message("Message m4"));
        publisher1.publish(topic1.getTopicId().toString(), new Message("Message m5"));
        // Reset offset for subscriber1 on topic1 (for example, to re-process messages).
//        kafkaController.resetOffset(topic1.getTopicId(), subscriber1, 0);
        // Allow some time before shutting down.
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        kafkaController.shutdown();



    }
}
