package com.notificationservice.notification_service.service;

import com.notificationservice.notification_service.dto.OrderRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    @KafkaListener(topics = "order-Id", groupId = "Notification-Service")
    public void getOrderNumber(OrderRequest orderRequest){
        log.info("Received Order Id : {} Order Message : {}", orderRequest.getId(), orderRequest.getMessage());
    }
}
