package org.overcode250204.orderservice.mapper;

import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.entities.Order;
import org.overcode250204.orderservice.entities.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderDTO toDTO(Order order) {
        if (order == null) return null;

        List<OrderDTO.OrderItemDTO> items = order.getItems().stream()
                .map(this::toDTOItem)
                .collect(Collectors.toList());

        return OrderDTO.builder()
                .id(order.getId())
                .orderNo(order.getOrderNo())
                .userId(order.getUserId())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .currency(order.getCurrency())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .items(items)
                .build();
    }

    public OrderDTO.OrderItemDTO toDTOItem(OrderItem item) {
        return OrderDTO.OrderItemDTO.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .productName(item.getProductName())
                .unitPrice(item.getUnitPrice())
                .quantity(item.getQuantity())
                .totalPrice(item.getTotalPrice())
                .build();
    }

    public Order toEntity(OrderDTO orderDTO) {
        if (orderDTO == null) return null;
        return Order.builder()
                .id(orderDTO.getId())
                .userId(orderDTO.getUserId())
                .currency(orderDTO.getCurrency())
                .status(orderDTO.getStatus())
                .totalAmount(orderDTO.getTotalAmount())
                .orderNo(orderDTO.getOrderNo())
                .createdAt(orderDTO.getCreatedAt())
                .updatedAt(orderDTO.getUpdatedAt())
                .build();
    }

    public List<OrderItem> toEntityItems(List<OrderDTO.OrderItemDTO> itemsDTO, Order order) {
        return itemsDTO.stream()
                .map(itemDTO -> OrderItem.builder()
                        .order(order)
                        .productId(itemDTO.getProductId())
                        .productName(itemDTO.getProductName())
                        .unitPrice(itemDTO.getUnitPrice())
                        .quantity(itemDTO.getQuantity())
                        .totalPrice(itemDTO.getTotalPrice())
                        .build()
                ).collect(Collectors.toList());
    }
}