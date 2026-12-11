package com.nft.kafka_demo.producer.service;

import com.nft.kafka_demo.avro.PaymentEvent;

import org.springframework.stereotype.Service;
import com.nft.kafka_demo.producer.template.CustomKafkaTemplate;

@Service
public class ProducerService {

    private final CustomKafkaTemplate<String, PaymentEvent> kafkaTemplate;


    public ProducerService(CustomKafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topicName, PaymentEvent paymentEvent) {
        kafkaTemplate.sendMessage(topicName, "Initiate", paymentEvent);
    }

}
