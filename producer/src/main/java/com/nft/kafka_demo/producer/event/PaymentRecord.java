package com.nft.kafka_demo.producer.event;

public record PaymentRecord(String userId, String action) {
}
