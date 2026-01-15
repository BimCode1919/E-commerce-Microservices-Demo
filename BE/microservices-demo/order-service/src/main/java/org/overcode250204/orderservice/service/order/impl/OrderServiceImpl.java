package org.overcode250204.orderservice.service.order.impl;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.entities.Order;

import org.overcode250204.orderservice.entities.OrderItem;
import org.overcode250204.orderservice_common.enums.OrderStatus;
import org.overcode250204.orderservice_common.events.OrderCreatedEvent;
import org.overcode250204.orderservice.exceptions.ResourceNotFoundException;
import org.overcode250204.orderservice.mapper.OrderMapper;
import org.overcode250204.orderservice.repository.OrderRepository;
import org.overcode250204.orderservice.service.order.OrderService;
import org.overcode250204.orderservice.service.redis.RedisCartService;
import org.overcode250204.orderservice_common.events.OrderItemEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {


    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final RedisCartService redisCartService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public OrderDTO createOrder(String userId) {
        List<OrderDTO.OrderItemDTO> cartItems = redisCartService.getCart(userId);
        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty, cannot create order");
        }
        Order order = null;
        try {
            Long totalAmount = cartItems.stream()
                    .mapToLong(item -> item.getUnitPrice() * item.getQuantity())
                    .sum();
            order = Order.builder()
                    .userId(userId)
                    .orderNo("ORD-" + System.currentTimeMillis())
                    .status(OrderStatus.NEW)
                    .totalAmount(totalAmount)
                    .currency("USD")
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();
            order.setItems(orderMapper.toEntityItems(cartItems, order));
        } catch (Exception e) {
            throw new ResourceNotFoundException(e.getMessage());
        }

        Order savedOrder = orderRepository.save(order);

        redisCartService.saveOrderUserMapping(savedOrder.getOrderNo(), userId);

        OrderCreatedEvent orderEvent = new OrderCreatedEvent();
        orderEvent.setOrderNo(savedOrder.getOrderNo());
        orderEvent.setUserId(userId);
        orderEvent.setAccountId(savedOrder.getUserId());
        orderEvent.setStatus(savedOrder.getStatus().name());
        orderEvent.setTotalAmount(savedOrder.getTotalAmount());
        orderEvent.setCurrency(savedOrder.getCurrency());

        List<OrderItemEvent> itemEvents = savedOrder.getItems().stream()
                .map(item -> new OrderItemEvent(item.getProductId(),
                        item.getQuantity())).toList();

        orderEvent.setItems(itemEvents);


        try {
            kafkaTemplate.send("order.created.topic", orderEvent.getOrderNo(), orderEvent);
        } catch (Exception e) {
            System.out.println("Order save failed, fallback to send event only: " + e.getMessage());
        }

        return orderMapper.toDTO(order);
    }

    @Override
    public List<OrderDTO> getOrdersByUserId(String userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(orderMapper::toDTO)
                .toList();
    }

    private org.overcode250204.orderservice_common.dtos.OrderItemDTO mapToEvent(OrderItem item) {
        org.overcode250204.orderservice_common.dtos.OrderItemDTO dto = new org.overcode250204.orderservice_common.dtos.OrderItemDTO();
        dto.setUnitPrice(item.getUnitPrice());
        dto.setQuantity(item.getQuantity());
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setProductName(item.getProductName());
        dto.setTotalPrice(item.getUnitPrice() * item.getQuantity());
        return dto;

    }

    private org.overcode250204.orderservice_common.dtos.OrderDTO mapToDTO(Order order) {
        org.overcode250204.orderservice_common.dtos.OrderDTO orderDTO = new org.overcode250204.orderservice_common.dtos.OrderDTO();
        orderDTO.setId(order.getId());
        orderDTO.setUserId(order.getUserId());
        orderDTO.setOrderNo(order.getOrderNo());
        orderDTO.setStatus(order.getStatus());
        orderDTO.setTotalAmount(order.getTotalAmount());
        orderDTO.setCurrency("USD");
        orderDTO.setCreatedAt(order.getCreatedAt());
        orderDTO.setUpdatedAt(order.getUpdatedAt());
        orderDTO.setItems(order.getItems().stream().map(this::mapToEvent).toList());
        return orderDTO;


    }


}



