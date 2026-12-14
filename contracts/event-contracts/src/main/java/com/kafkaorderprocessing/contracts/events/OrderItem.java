package com.kafkaorderprocessing.contracts.events;

import java.math.BigDecimal;

/*
{
  "productId": "LAPTOP-001",
  "quantity": 2,
  "unitPrice": 899.99
}
*/
public record OrderItem(String productId, int quantity, BigDecimal unitPrice) {

}
