package com.shopopedia.notification.event;

import java.time.LocalDateTime;

public record OrderCreatedEvent(
        String eventType,
        Long orderId,
        Long userId,
        Double amount,
        LocalDateTime timestamp
) {
}