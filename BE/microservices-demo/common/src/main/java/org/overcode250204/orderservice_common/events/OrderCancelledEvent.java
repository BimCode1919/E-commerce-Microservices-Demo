package org.overcode250204.orderservice_common.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderCancelledEvent {
    private String orderNo;
    private String reason;
    private List<OrderItemEvent> items;
}
