package com.nft.kafka_demo.consume.service;

import com.nft.kafka_demo.avro.PaymentEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private static final Logger log = LoggerFactory.getLogger(ConsumerService.class);

    @KafkaListener(
            topics = "${app.kafka.topics.payment-events:payment-event}",
            groupId = "${spring.kafka.consumer.group-id:payment-notify-event-group}"
    )
    public void onMessage(ConsumerRecord<String, PaymentEvent> record, Acknowledgment ack) {
        try {
            PaymentEvent event = record.value();
            log.info(
                    "Consumed event | key={} | partition={} | offset={} | userId={} | action={} | timestamp={}",
                    record.key(),
                    record.partition(),
                    record.offset(),
                    event.getUserId(),
                    event.getAction(),
                    event.getTimestamp()
            );

            // Process business logic here (e.g., save to DB, call downstream API)

            if (ack != null) {
                ack.acknowledge();
            }
        } catch (Exception ex) {
            log.error("Failed processing record at offset {}", record.offset(), ex);
            throw ex;
        }
    }
}
