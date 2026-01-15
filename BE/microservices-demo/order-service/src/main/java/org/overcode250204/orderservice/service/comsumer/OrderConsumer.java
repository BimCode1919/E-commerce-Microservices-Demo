package org.overcode250204.orderservice.service.comsumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.overcode250204.orderservice.entities.Order;
import org.overcode250204.orderservice.repository.OrderRepository;
import org.overcode250204.orderservice_common.enums.OrderStatus;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderConsumer {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "payment-update-topic", groupId = "product-service-group-v4")
    public void handlePaymentUpdate(PaymentEvent paymentEvent) {
        log.info("Received PaymentEvent for order {}: {}", paymentEvent.getOrderNo(), paymentEvent.getStatus());

        Order order = orderRepository.findByOrderNo(paymentEvent.getOrderNo())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.CANCELED || order.getStatus() == OrderStatus.PAID) {
            log.info("Order {} already processed (status = {}), skip", order.getOrderNo(), order.getStatus());
            return;
        }

        if ("PENDING".equals(paymentEvent.getStatus())) {
            order.setStatus(OrderStatus.CREATED);
        } else if ("FAILED".equals(paymentEvent.getStatus())) {
            order.setStatus(OrderStatus.CANCELED);
        } else if ("PAID".equals(paymentEvent.getStatus())) {
            order.setStatus(OrderStatus.PAID);
        }

        orderRepository.save(order);

    }

}
