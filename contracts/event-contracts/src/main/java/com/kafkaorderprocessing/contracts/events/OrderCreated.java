package com.kafkaorderprocessing.contracts.events;

import java.util.List;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * @param eventId globally unique identifier for OrderCreated event
 * @param eventVersion possible compatibility for when event structure changes
 * @param occurredAt timestamp independent of local time zones, registers the moment event happened
 * @param orderId globally unique identifier for the order the event is created for
 * @param customerId identifier for the customer the event is created for
 * @param items list containing OrderItems (products)
 * @param totalAmount financial values should not use floating point numbers, total order value
 * @param currency currency code, e.g. EUR
 */
public record OrderCreated(
    UUID eventId,
    int eventVersion,
    Instant occurredAt,
    UUID orderId,
    String customerId,
    List<OrderItem> items,
    BigDecimal totalAmount,
    String currency
) {
    public OrderCreated {
        items = List.copyOf(items);
    }

}
