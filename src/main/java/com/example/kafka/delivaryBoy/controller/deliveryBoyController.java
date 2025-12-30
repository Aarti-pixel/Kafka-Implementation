package com.example.kafka.delivaryBoy.controller;

import com.example.kafka.delivaryBoy.service.deliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/publish")
public class deliveryBoyController {

    @Autowired
    private deliveryService deliveryservice;

    @PostMapping()
    private ResponseEntity<String> updateLocation(){
        for(int i=1;i<=100000;i++){
            deliveryservice.updateLocation(Math.random()*100+"243"+Math.floor(Math.random()*100));
        }
        return new  ResponseEntity<>("message updated ",HttpStatus.CREATED);

    }
}
