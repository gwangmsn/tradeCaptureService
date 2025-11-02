package com.example.instructions.service;


import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(topics = "instructions.inbound", groupId = "kafka-dev")
public class KafkaMessageHandler {
    @KafkaHandler
    public void handleStringMessage(String message) {
        System.out.println("Received String message: " + message);
    }
    @KafkaHandler
    public void handleCustomObjectMessage(String customObject) {
        System.out.println("Received CustomObject message: " + customObject);
    }
    @KafkaHandler(isDefault = true)
    public void handleDefaultMessage(Object message) {
        System.out.println("Received unknown message type: " + message);
    }
}

