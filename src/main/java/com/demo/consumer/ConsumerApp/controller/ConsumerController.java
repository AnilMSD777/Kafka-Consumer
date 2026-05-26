package com.demo.consumer.ConsumerApp.controller;

import com.demo.consumer.ConsumerApp.services.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumer")
public class ConsumerController {
    @Autowired
    private ConsumerService consumerService;
    @GetMapping
    public ResponseEntity<Object> consumeData(){
        return new ResponseEntity<>("Received", HttpStatus.OK);
    }
}
