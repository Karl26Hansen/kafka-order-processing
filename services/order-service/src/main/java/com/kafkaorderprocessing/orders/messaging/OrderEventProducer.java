package com.kafkaorderprocessing.orders.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.kafkaorderprocessing.contracts.events.OrderCreated;

@Service
public class OrderEventProducer {
    
    private static final Logger log = LoggerFactory.getLogger(OrderEventProducer.class);

    private static final String TOPIC = "order.created";

    private final KafkaTemplate<String, OrderCreated> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, OrderCreated> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(OrderCreated event) {
        // orderId is key because Kafka partitions messages.
        // Messages with the same key are routed to the same partition.
        String messageKey = event.orderId().toString();

        kafkaTemplate.send(TOPIC, messageKey, event)
        .whenComplete((result, exception) -> {
            if (exception != null) {
                log.error(
                    "Failed to publish OrderCreated for order {}",
                    event.orderId(),
                    exception
                );
                return;
            }

            log.info(
                "Published OrderCreated: orderId={}, topic={}, partition={}, offset={}",
                event.orderId(),
                result.getRecordMetadata().topic(),
                result.getRecordMetadata().partition(),
                result.getRecordMetadata().offset()
            );
        });
    }
}
