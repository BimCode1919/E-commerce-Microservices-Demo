package org.overcode250204.orderservice.dto;

import lombok.*;
import org.overcode250204.orderservice_common.enums.OrderStatus;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO implements Serializable {
    private Long id;
    private String orderNo;
    private String userId;
    private OrderStatus status;
    private Long totalAmount;
    private String currency = "VND";
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<OrderItemDTO> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OrderItemDTO  implements Serializable{
        private Long id;
        private Long productId;
        private String productName;
        private Long unitPrice;
        private Integer quantity;
        private Double totalPrice;
    }
}

