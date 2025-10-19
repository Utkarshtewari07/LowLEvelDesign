package Kafka;

import java.util.concurrent.atomic.AtomicInteger;

public class TopicSubscriber {

    Topic topic;
    ISubscriber subscriber;
    private final AtomicInteger offset;

    public TopicSubscriber(Topic topic, ISubscriber subscriber){
        this.subscriber=subscriber;
        this.topic=topic;
        this.offset = new AtomicInteger(0);;
    }

    public ISubscriber getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(ISubscriber subscriber) {
        this.subscriber = subscriber;
    }

    public Topic getTopic() {
        return topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public AtomicInteger getOffset() {
        return offset;
    }
}
