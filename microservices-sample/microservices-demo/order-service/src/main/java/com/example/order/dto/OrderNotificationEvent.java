package com.example.order.dto;

public record OrderNotificationEvent(
        Long orderId,
        Long productId,
        Integer quantity,
        String message
) {
}