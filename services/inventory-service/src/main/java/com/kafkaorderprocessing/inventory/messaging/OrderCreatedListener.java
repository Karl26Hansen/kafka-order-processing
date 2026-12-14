package com.kafkaorderprocessing.inventory.messaging;

import com.kafkaorderprocessing.contracts.events.OrderCreated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);

    @KafkaListener(topics = "order.created")
    public void HandleOrderCreated(OrderCreated event) {

        log.info("Received OrderCreated event!");

        log.info("Event ID: {}", event.eventId());
        log.info("Order ID: {}", event.orderId());
        log.info("Customer ID: {}", event.customerId());
        log.info("Total amount: {} {}", event.totalAmount(), event.currency());

        event.items().forEach(item -> 
            log.info( "Product: {}, quantity: {}, unit price: {}",
                        item.productId(),
                        item.quantity(),
                        item.unitPrice()
                    )
        );
    }
}
