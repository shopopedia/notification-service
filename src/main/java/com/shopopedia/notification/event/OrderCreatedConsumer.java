package com.shopopedia.notification.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedConsumer {

    @KafkaListener(
            topics = "order-created-topic",
            groupId = "notification-service-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("====================================");
        System.out.println("ORDER CREATED EVENT RECEIVED");
        System.out.println("Order Id : " + event.orderId());
        System.out.println("User Id  : " + event.userId());
        System.out.println("Amount   : " + event.amount());
        System.out.println("Action   : Sending order confirmation notification");
        System.out.println("====================================");
    }
}