package com.example.instructions.service;

import com.example.instructions.config.KafkaConfig;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class KafkaProducerService {
//    @Value("kafka.topic.producer")
    private String topic= "instructions.outbound";
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void postMessage(String message) {

        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

// Create the producer
        try (Producer<String, String> producer = new KafkaProducer<>(props)) {

                String key = "key";

// Send a message
                producer.send(new ProducerRecord<>(topic, key, message), (metadata, exception) -> {
                    if (exception == null) {
                        System.out.printf("Sent message: key=%s, value=%s, partition=%d, offset=%d%n",
                                key, message, metadata.partition(), metadata.offset());
                    } else {
                        exception.printStackTrace();
                    }
                });
            }
    }

    public void sendMessage(String message) {
        kafkaTemplate.send(topic, message);
        System.out.println("Message sent: " + message);
    }
}
