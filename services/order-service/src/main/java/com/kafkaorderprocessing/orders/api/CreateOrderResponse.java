package com.kafkaorderprocessing.orders.api;

import java.util.UUID;

public record CreateOrderResponse(UUID oderId, String status) {

}
