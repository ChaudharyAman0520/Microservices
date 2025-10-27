package com.orderservice.order_service.service;

import com.orderservice.order_service.dto.request.OrderRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentLinkedQueue;


@Service
@Slf4j
public class OrderService {

    private final KafkaTemplate<String, OrderRequest> kafkaTemplate;
    private final ConcurrentLinkedQueue<OrderRequest> orderQueue = new ConcurrentLinkedQueue<>();

    @Autowired
    public OrderService(KafkaTemplate<String, OrderRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void addToQueue(OrderRequest orderRequest){
        orderQueue.add(orderRequest);
        log.info("Message {} added To Queue",orderRequest.getMessage());
    }

    @Scheduled(fixedRate = 10000)
    public void processOrder(){
        while(!orderQueue.isEmpty()){
            OrderRequest orderRequest = orderQueue.poll();
            if(orderRequest!=null){
                kafkaTemplate.send("order-Id", orderRequest);
                log.info("Order Sent To Kafka");
            }
        }
    }

}
