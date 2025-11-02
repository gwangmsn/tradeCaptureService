package com.example.instructions.service;

import org.apache.kafka.clients.admin.Admin;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.CreateTopicsResult;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.KafkaFuture;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Properties;

@Service
public class KfkaService {
    public Properties getKafkaProperties() {
        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        return props;
    }

    public void createTopic(String topic) {

        try (Admin admin = Admin.create(getKafkaProperties())) {
            int partitions = 1;
            short replicationFactor = 1;
            NewTopic newTopic = new NewTopic(topic, partitions, replicationFactor);
            CreateTopicsResult result = admin.createTopics(Collections.singleton(newTopic));
            KafkaFuture<Void> future = result.values().get(topic);
            future.get();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public boolean PostKafaMessage(String message) {
        boolean ret = true;
        try (Producer<String, String> producer = new KafkaProducer<>(getKafkaProperties())) {
            for (int i = 0; i < 10; i++) {
                String key = "Key" + i;
                String value = "Message " + i;

// Send a message
                producer.send(new ProducerRecord<>("instructions.outbound", key, value), (metadata, exception) -> {
                    if (exception == null) {
                        System.out.printf("Sent message: key=%s, value=%s, partition=%d, offset=%d%n",
                                key, value, metadata.partition(), metadata.offset());
                    } else {
                        exception.printStackTrace();
                        throw new RuntimeException(exception);
                    }
                });
            }
        }catch (RuntimeException e) {
            e.printStackTrace();
            ret = false;
        }
        return ret;
    }

}
