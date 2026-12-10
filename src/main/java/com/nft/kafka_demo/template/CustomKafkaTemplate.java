package com.nft.kafka_demo.template;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CustomKafkaTemplate<T, V> {

    private final KafkaTemplate<T, V> kafkaTemplate;


    public CustomKafkaTemplate(KafkaTemplate<T, V> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topicName, V message) {
        kafkaTemplate.send(topicName, message);
    }
}
