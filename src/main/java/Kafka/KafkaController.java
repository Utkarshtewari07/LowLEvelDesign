package Kafka;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Topic --> Logical Distinction/category of data.
 * Multiple Producers can publish data to a topic and multiple Consumer can consume data from a topic
 * Each topic is split into many partitions which act as a unit of parallelism in kafka
 * Partitions allows us to enable horizontal scaling
 * Each partition is ordered, immutable sequence of message
 * Messages within a partition are assigned an offset
 * Offset enable us to achieve exactly once delivery, atleast once delivery or atmost once delivery
 *
 */

public class KafkaController {

    // Map of topic IDs to Topic objects.
    private final Map<String, Topic> topics;
    // Map of topic IDs to their list of TopicSubscriber associations.
    private final Map<String, List<TopicSubscriber>> topicSubscribers;
    // ExecutorService to run subscriber tasks concurrently.
    private final ExecutorService subscriberExecutor;
    private final AtomicInteger topicIdCounter;

    public KafkaController(){
        topics = new ConcurrentHashMap<>();
        topicSubscribers = new ConcurrentHashMap<>();
        // Using a cached thread pool to dynamically manage threads.
        subscriberExecutor = Executors.newCachedThreadPool();
        topicIdCounter = new AtomicInteger(0);
    }

    public Topic createTopic(String topicName){
        Topic topic =  new Topic(this,topicName);
        topics.put(topic.getTopicId().toString(),topic);
        topicSubscribers.put(topic.getTopicId().toString(), new CopyOnWriteArrayList<>());
        System.out.println("Created topic: " + topicName + " with id: " + topic.getTopicId());
        return topic;
    }

    public void subscribe(ISubscriber subscriber, String topicId) {
        Topic topic = topics.get(topicId);
        if (topic == null) {
            System.err.println("Topic with id " + topicId + " does not exist");
            return;
        }
        TopicSubscriber ts = new TopicSubscriber(topic, subscriber);
        topicSubscribers.get(topicId).add(ts);
        // Submit the subscriber task to the executor.
        subscriberExecutor.submit(new TopicSubscriberController(ts));
        System.out.println(
                "Subscriber " + ((Subscriber)subscriber).getSubscriberId() + " subscribed to topic: " + topic.getTopicName());
    }

    public void publish(IPublisher publisher, String topicId, Message message) {
        Topic topic = topics.get(topicId);
        if (topic == null) {
            throw new IllegalArgumentException("Topic with id " + topicId + " does not exist");
        }
        topic.addMessage(message);
        // wake up each subscriber on its own monitor
        List<TopicSubscriber> subs = topicSubscribers.get(topicId);
        for (TopicSubscriber topicSubscriber : subs) {
            synchronized (topicSubscriber) {
                topicSubscriber.notify();
            }
        }
        System.out.println(
                "Message  + message.getMessage() +  published to topic: " + topic.getTopicName());
    }

    public void shutdown() {
        subscriberExecutor.shutdown();
        try {
            if (!subscriberExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                subscriberExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            subscriberExecutor.shutdownNow();
        }
    }

}
