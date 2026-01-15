package org.overcode250204.productservice.services.interfaces;

import org.overcode250204.orderservice_common.events.OrderItemEvent;

import java.util.List;

public interface OrderEventConsumerService {
    boolean reserveStock(List<OrderItemEvent> items);
    void releaseStock(List<OrderItemEvent> items);

}
