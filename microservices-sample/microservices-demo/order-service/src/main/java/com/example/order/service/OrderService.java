package com.example.order.service;

import com.example.order.client.ProductFeignClient;
import com.example.order.entity.Order;
import com.example.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.example.order.dto.OrderNotificationEvent;
import com.example.order.service.OrderKafkaProducer;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final ProductFeignClient productClient;
    private final OrderKafkaProducer kafkaProducer;

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }
    //kafka event create
    public Order create(Order order) {

        // 1. Check product exists
        productClient.getById(order.getProductId());

        // 2. Reset ID
        order.setId(null);

        // 3. Save order in database
        Order savedOrder = repository.save(order);

        // 4. Create notification event
        OrderNotificationEvent event =
                new OrderNotificationEvent(
                        savedOrder.getId(),
                        savedOrder.getProductId(),
                        savedOrder.getQuantity(),
                        "Order created successfully!"
                );

        // 5. Send notification through Kafka
        kafkaProducer.sendNotification(event);

        // 6. Return saved order
        return savedOrder;
    }

    public Order update(Long id, Order order) {
        Order existing = getById(id);
        productClient.getById(order.getProductId());
        existing.setProductId(order.getProductId());
        existing.setQuantity(order.getQuantity());
        return repository.save(existing);
    }

    public void delete(Long id) {
        getById(id);
        repository.deleteById(id);
    }
}
