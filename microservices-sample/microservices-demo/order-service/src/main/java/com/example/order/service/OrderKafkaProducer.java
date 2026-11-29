package com.example.order.service;


import com.example.order.dto.OrderNotificationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderKafkaProducer {

    private final KafkaTemplate<String, OrderNotificationEvent> kafkaTemplate;

    public OrderKafkaProducer(KafkaTemplate<String, OrderNotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(OrderNotificationEvent event){
        kafkaTemplate.send("order-notification", event);
    System.out.println("Order event sent to Kafka");


}



}
