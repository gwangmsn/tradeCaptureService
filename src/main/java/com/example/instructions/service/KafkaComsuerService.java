package com.example.instructions.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Service
public class KafkaComsuerService {
    @Autowired
    CryptoService cryptoService;

    @KafkaListener(topics = "instructions.inbound", groupId = "kafka-dev")
    public void consume(String message) {
        String decrptedMessage = cryptoService.decrypt(message);
        System.out.println("Message received: " + decrptedMessage);
    }
    @KafkaListener(topics = "instructions.outbound", groupId = "kafka-dev")
    public void consume1(String message) {
        String decrptedMessage = cryptoService.decrypt(message);
        System.out.println("Message received: " + decrptedMessage);
    }
    public void consume2(String message) {
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("group.id", "kafka-dev");
        props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        props.put("auto.offset.reset", "earliest");
        props.setProperty("enable.auto.commit", "true");
        props.setProperty("auto.commit.interval.ms", "1000");
        // Create the consumer
        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)) {
            List topicList = new ArrayList<>();
            topicList.add("instructions.inbound");
            topicList.add("instructions.outbound");
            consumer.subscribe(topicList);

            // Poll for new messages
            while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
                for (ConsumerRecord<String, String> record : records) {
                    System.out.printf("Received message: key=%s, value=%s, partition=%d, offset=%d%n",
                            record.key(), record.value(), record.partition(), record.offset());
                }
            }
        }
    }
}
