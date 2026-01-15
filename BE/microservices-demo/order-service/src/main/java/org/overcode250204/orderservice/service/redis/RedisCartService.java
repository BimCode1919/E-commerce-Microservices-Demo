package org.overcode250204.orderservice.service.redis;

import org.overcode250204.orderservice.dto.OrderDTO;

import java.util.List;

public interface RedisCartService {
    List<OrderDTO.OrderItemDTO> getCart(String userId);
    void saveCart(String userId, List<OrderDTO.OrderItemDTO> items);
    List<OrderDTO.OrderItemDTO> mergeCart(String userId, List<OrderDTO.OrderItemDTO> newItems);
    void clearCart(String userId);
    List<OrderDTO.OrderItemDTO> updateQuantity(String userId, Long productId, int quantity);
    public List<OrderDTO.OrderItemDTO> removeItem(String userId, Long productId);
    void saveOrderUserMapping(String orderNo, String userId);
    String getUserIdByOrderNo(String orderNo);
    void deleteOrderUserMapping(String orderNo);

}
