package com.demo.consumer.ConsumerApp.services;

import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {
    @KafkaListener(topics="test1-topic",groupId="location-group1")
    public void consumeData(String location){
        System.out.println("Location :" + location);
    }
}
