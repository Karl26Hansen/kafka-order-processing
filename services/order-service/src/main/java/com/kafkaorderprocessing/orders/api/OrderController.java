package com.kafkaorderprocessing.orders.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafkaorderprocessing.orders.OrderApplicationService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderApplicationService orderApplicationService;

    public OrderController(OrderApplicationService orderApplicationService) {
        this.orderApplicationService = orderApplicationService;
    }

    public ResponseEntity<CreateOrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        var orderId = orderApplicationService.createOrder(request);

        return ResponseEntity.accepted().body(
            new CreateOrderResponse(orderId, "PENDING")
        );
    }
}
