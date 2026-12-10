package com.nft.kafka_demo.service;

import com.nft.kafka_demo.avro.PaymentEvent;
import com.nft.kafka_demo.template.CustomKafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {

    private final CustomKafkaTemplate<String, PaymentEvent> kafkaTemplate;


    public ProducerService(CustomKafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topicName, PaymentEvent paymentEvent) {
        kafkaTemplate.sendMessage(topicName, paymentEvent);
    }

}
