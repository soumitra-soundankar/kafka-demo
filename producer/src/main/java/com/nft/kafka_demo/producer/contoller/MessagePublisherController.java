package com.nft.kafka_demo.producer.contoller;

import com.nft.kafka_demo.avro.PaymentEvent;
import com.nft.kafka_demo.producer.event.PaymentRecord;
import com.nft.kafka_demo.producer.service.ProducerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessagePublisherController {

    private final ProducerService producerService;

    public MessagePublisherController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String publish(@RequestBody PaymentRecord message) {
        PaymentEvent paymentEvent =  PaymentEvent.newBuilder()
                .setUserId(message.userId())
                .setAction(message.action())
                .setTimestamp(System.currentTimeMillis())
                .build();
        producerService.sendMessage("payment-event", paymentEvent);
        return "Message sent to Kafka";
    }
}
