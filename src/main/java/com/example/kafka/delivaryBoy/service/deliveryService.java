package com.example.kafka.delivaryBoy.service;

import com.example.kafka.delivaryBoy.config.AppConstants;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class deliveryService {
    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    private Logger logger= LoggerFactory.getLogger(deliveryService.class);

    public boolean updateLocation(String location ){
        kafkaTemplate.send(AppConstants.LOCATION_VALUE,location);
        logger.info("message send successfully");
        return true;
    }
}
