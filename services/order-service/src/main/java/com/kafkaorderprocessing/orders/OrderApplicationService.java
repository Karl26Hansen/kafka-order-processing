package com.kafkaorderprocessing.orders;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kafkaorderprocessing.contracts.events.OrderCreated;
import com.kafkaorderprocessing.contracts.events.OrderItem;
import com.kafkaorderprocessing.orders.api.CreateOrderItemRequest;
import com.kafkaorderprocessing.orders.api.CreateOrderRequest;
import com.kafkaorderprocessing.orders.messaging.OrderEventProducer;

@Service
public class OrderApplicationService {

    private final OrderEventProducer eventProducer;

    public OrderApplicationService(OrderEventProducer eventProducer) {
        this.eventProducer = eventProducer;
    }

    public UUID createOrder(CreateOrderRequest request) {

        UUID orderId = UUID.randomUUID();

        List<OrderItem> items = request.items().stream()
            .map(this::toOrderItem)
            .toList();

        BigDecimal totalAmount = items.stream()
            .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        OrderCreated event = new OrderCreated(UUID.randomUUID(), 1, Instant.now(), orderId, request.customerId(), items, totalAmount, "EUR");

        eventProducer.publish(event);

        return orderId;
    }

    private OrderItem toOrderItem(CreateOrderItemRequest item) {
        return new OrderItem(item.productId(), item.quantity(), item.unitPrice());
    }

}
