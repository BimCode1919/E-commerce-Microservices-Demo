package org.overcode250204.orderservice.controllers;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.service.redis.RedisCartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders/cart")
@RequiredArgsConstructor
public class CartController {

    private final RedisCartService redisCartService;

    @PostMapping("/{userId}/add")
    public ResponseEntity<List<OrderDTO.OrderItemDTO>> addToCart(
            @PathVariable String userId,
            @RequestBody List<OrderDTO.OrderItemDTO> items
    ) {
        List<OrderDTO.OrderItemDTO> updatedCart = redisCartService.mergeCart(userId, items);
        return ResponseEntity.ok(updatedCart);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderDTO.OrderItemDTO>> getCart(@PathVariable String userId) {
        return ResponseEntity.ok(redisCartService.getCart(userId));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) {
        redisCartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}/items/{productId}")
    public ResponseEntity<List<OrderDTO.OrderItemDTO>> updateQuantity(
            @PathVariable String userId,
            @PathVariable Long productId,
            @RequestParam int quantity
    ) {
        return ResponseEntity.ok(redisCartService.updateQuantity(userId, productId, quantity));
    }

    // ✅ Xóa sản phẩm khỏi giỏ
    @DeleteMapping("/{userId}/items/{productId}")
    public ResponseEntity<List<OrderDTO.OrderItemDTO>> removeItem(
            @PathVariable String userId,
            @PathVariable Long productId
    ) {
        return ResponseEntity.ok(redisCartService.removeItem(userId, productId));
    }
}


