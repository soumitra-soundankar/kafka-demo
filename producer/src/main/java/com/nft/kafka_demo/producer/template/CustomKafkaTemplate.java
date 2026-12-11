package com.nft.kafka_demo.producer.template;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CustomKafkaTemplate<K, V> {

    private final KafkaTemplate<K, V> kafkaTemplate;


    public CustomKafkaTemplate(KafkaTemplate<K, V> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topicName, K key, V message) {
        kafkaTemplate.send(topicName, key , message);
    }
}
