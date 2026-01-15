package org.overcode250204.orderservice.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.overcode250204.orderservice.entities.Order;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {

    private Long id;


    private Order order;


    private Long productId;


    private String productName;


    private Long unitPrice;


    private Integer quantity;


    private Long totalPrice;
}
