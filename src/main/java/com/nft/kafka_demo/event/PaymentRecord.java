package com.nft.kafka_demo.event;

public record PaymentRecord(String userId, String action) {
}
