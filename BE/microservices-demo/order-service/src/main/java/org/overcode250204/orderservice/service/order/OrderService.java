package org.overcode250204.orderservice.service.order;

import org.overcode250204.orderservice.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    OrderDTO createOrder(String userId);
    List<OrderDTO> getOrdersByUserId(String userId);
}

