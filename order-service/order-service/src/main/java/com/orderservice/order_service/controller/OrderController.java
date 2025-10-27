package com.orderservice.order_service.controller;

import com.orderservice.order_service.dto.request.OrderRequest;
import com.orderservice.order_service.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendOrder(@RequestBody OrderRequest orderRequest){
        try{
            orderService.addToQueue(orderRequest);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("✅ Message Sent To Kafka");
        }catch(Exception e){
            log.info("Failed To Send Message");
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("❌ Failed To Send Message");
        }
    }
}
