package org.overcode250204.statsservice.services;

import org.overcode250204.orderservice_common.events.OrderCreatedEvent;
import org.overcode250204.orderservice_common.events.OrderEvent;
import org.overcode250204.orderservice_common.events.OrderPaidEvent;
import org.overcode250204.orderservice_common.events.PaymentEvent;

public interface StatsConsumerService {
    void handleOrder(OrderCreatedEvent event);
    void handlePayment(PaymentEvent event);
}
