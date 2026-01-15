package org.overcode250204.orderservice.service.redis.impl;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.service.redis.RedisCartService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisCartServiceImpl implements RedisCartService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final String CART_KEY_PREFIX = "cart:";
    private final String ORDER_USER_KEY_PREFIX = "order-user:";

    @Override
    public List<OrderDTO.OrderItemDTO> getCart(String userId) {
        List<OrderDTO.OrderItemDTO> items = (List<OrderDTO.OrderItemDTO>) redisTemplate.opsForValue()
                .get(CART_KEY_PREFIX + userId);
        return items != null ? items : new ArrayList<>();
    }

    @Override
    public void saveCart(String userId, List<OrderDTO.OrderItemDTO> items) {
        redisTemplate.opsForValue().set(CART_KEY_PREFIX + userId, items);
    }

    @Override
    public List<OrderDTO.OrderItemDTO> mergeCart(String userId, List<OrderDTO.OrderItemDTO> newItems) {
        List<OrderDTO.OrderItemDTO> currentItems = getCart(userId);
        for (OrderDTO.OrderItemDTO newItem : newItems) {
            boolean exists = false;
            for (OrderDTO.OrderItemDTO existingItem : currentItems) {
                if (existingItem.getProductId().equals(newItem.getProductId())) {
                    existingItem.setQuantity(existingItem.getQuantity() + newItem.getQuantity());
                    existingItem.setTotalPrice((double) (existingItem.getUnitPrice() * existingItem.getQuantity()));
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                newItem.setTotalPrice((double) (newItem.getUnitPrice() * newItem.getQuantity()));
                currentItems.add(newItem);
            }
        }
        saveCart(userId, currentItems);
        return currentItems;
    }

    @Override
    public void clearCart(String userId) {
        redisTemplate.delete(CART_KEY_PREFIX + userId);
    }

    @Override
    public List<OrderDTO.OrderItemDTO> updateQuantity(String userId, Long productId, int quantity) {
        List<OrderDTO.OrderItemDTO> cart = getCart(userId);
        if (cart.isEmpty()) return cart;

        cart.stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst()
                .ifPresent(i -> {
                    i.setQuantity(quantity);
                    i.setTotalPrice((double) (i.getUnitPrice() * quantity));
                });

        saveCart(userId, cart);
        return cart;
    }

    @Override
    public List<OrderDTO.OrderItemDTO> removeItem(String userId, Long productId) {
        List<OrderDTO.OrderItemDTO> cart = getCart(userId);
        if (cart.isEmpty()) return cart;

        cart.removeIf(i -> i.getProductId().equals(productId));
        saveCart(userId, cart);
        return cart;
    }

    @Override
    public void saveOrderUserMapping(String orderNo, String userId) {
        redisTemplate.opsForValue().set(ORDER_USER_KEY_PREFIX + orderNo, userId);
    }

    @Override
    public String getUserIdByOrderNo(String orderNo) {
        return (String) redisTemplate.opsForValue().get(ORDER_USER_KEY_PREFIX + orderNo);
    }

    @Override
    public void deleteOrderUserMapping(String orderNo) {
        redisTemplate.delete(ORDER_USER_KEY_PREFIX + orderNo);
    }
}

