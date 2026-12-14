package com.kafkaorderprocessing.orders.api;

import java.math.BigDecimal;

public record CreateOrderItemRequest (String productId, int quantity, BigDecimal unitPrice) {  

}
