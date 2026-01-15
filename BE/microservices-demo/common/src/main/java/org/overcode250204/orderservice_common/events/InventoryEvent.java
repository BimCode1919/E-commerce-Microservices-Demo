package org.overcode250204.orderservice_common.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryEvent {
    private String orderNo;
    private String status;
    private String message;
    private Long totalAmount;
    private String currency;
    private List<OrderItemEvent> items;
}
