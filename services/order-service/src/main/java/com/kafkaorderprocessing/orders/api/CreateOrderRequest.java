package com.kafkaorderprocessing.orders.api;

import java.util.List;

public record CreateOrderRequest(String customerId, List<CreateOrderItemRequest> items) {

}
