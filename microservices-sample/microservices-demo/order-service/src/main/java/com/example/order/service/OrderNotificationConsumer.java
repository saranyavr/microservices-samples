package com.example.order.service;


import com.example.order.dto.OrderNotificationEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderNotificationConsumer {

    @KafkaListener(
            topics = "order-notification",
            groupId = "order-group"
    )
    public void receiveNotification(OrderNotificationEvent event) {

        System.out.println("===== ORDER NOTIFICATION =====");
        System.out.println("Order ID: " + event.orderId());
        System.out.println("Product ID: " + event.productId());
        System.out.println("Quantity: " + event.quantity());
        System.out.println("Message: " + event.message());
    }
}
