package org.overcode250204.orderservice.validator;

import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice_common.enums.OrderStatus;
import org.springframework.stereotype.Component;

@Component
public class OrderValidator {
    public void validate(OrderDTO orderDTO) {
        if (orderDTO == null) {
            throw new IllegalArgumentException("OrderDTO cannot be null");
        }
        if (orderDTO.getUserId() == null || orderDTO.getUserId().isBlank()) {
            throw new IllegalArgumentException("userId cannot be null or blank");
        }
        if (orderDTO.getItems() == null || orderDTO.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }

        long calculatedTotal = 0;
        for (OrderDTO.OrderItemDTO item : orderDTO.getItems()) {
            if (item.getProductId() == null) {
                throw new IllegalArgumentException("productId cannot be null");
            }
            if (item.getProductName() == null || item.getProductName().isBlank()) {
                throw new IllegalArgumentException("productName cannot be null or blank");
            }
            if (item.getUnitPrice() == null || item.getUnitPrice() <= 0) {
                throw new IllegalArgumentException("unitPrice must be positive");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new IllegalArgumentException("quantity must be positive");
            }
            long totalPrice = item.getUnitPrice() * item.getQuantity();
            if (item.getTotalPrice() != null && !item.getTotalPrice().equals(totalPrice)) {
                throw new IllegalArgumentException(
                        "totalPrice of item " + item.getProductId() + " is incorrect");
            }
            calculatedTotal += totalPrice;
        }

        if (orderDTO.getTotalAmount() != null && orderDTO.getTotalAmount() != calculatedTotal) {
            throw new IllegalArgumentException("totalAmount is incorrect");
        }

        if (orderDTO.getStatus() != null &&
                !(orderDTO.getStatus() == OrderStatus.NEW ||
                        orderDTO.getStatus() == OrderStatus.PAID ||
                        orderDTO.getStatus() == OrderStatus.SHIPPED ||
                        orderDTO.getStatus() == OrderStatus.CANCELED)) {
            throw new IllegalArgumentException("Invalid order status");
        }
    }
}
