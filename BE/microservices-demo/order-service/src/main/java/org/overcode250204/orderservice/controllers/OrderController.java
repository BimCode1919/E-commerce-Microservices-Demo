package org.overcode250204.orderservice.controllers;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.service.order.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{userId}/checkout")
    public ResponseEntity<OrderDTO> checkout(@PathVariable String userId) {
        return ResponseEntity.ok(orderService.createOrder(userId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByUser(@PathVariable String userId) {
        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
    }
}
