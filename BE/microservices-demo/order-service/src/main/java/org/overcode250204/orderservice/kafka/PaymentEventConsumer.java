package org.overcode250204.orderservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.overcode250204.orderservice.dto.OrderDTO;
import org.overcode250204.orderservice.service.redis.RedisCartService;
import org.overcode250204.orderservice_common.events.OrderCancelledEvent;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentEventConsumer {
    private final RedisCartService redisCartService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "payment-update-topic", groupId = "order-service-group")
    public void handlePaymentEvent(PaymentEvent paymentEvent) {
        log.info("Received PaymentEvent: {}", paymentEvent);

        String userId = redisCartService.getUserIdByOrderNo(paymentEvent.getOrderNo());
        String orderNo = paymentEvent.getOrderNo();

        if ("PAID".equals(paymentEvent.getStatus())) {
            redisCartService.clearCart(userId);
            redisCartService.deleteOrderUserMapping(orderNo);
        } else if ("FAILED".equals(paymentEvent.getStatus())) {

            List<OrderDTO.OrderItemDTO> cartItems = redisCartService.getCart(userId);
            if (cartItems == null || cartItems.isEmpty()) {
                log.warn(" No items found in Redis for rollback, order {}", orderNo);
            } else {
                OrderCancelledEvent cancelEvent = new OrderCancelledEvent();
                cancelEvent.setOrderNo(orderNo);
                cancelEvent.setItems(cartItems.stream()
                        .map(i -> new org.overcode250204.orderservice_common.events.OrderItemEvent(
                                i.getProductId(),
                                i.getQuantity()
                        ))
                        .toList());

                kafkaTemplate.send("order-cancel-topic","Payment fail" ,cancelEvent);
                log.warn("Payment failed -> rollback inventory for order {}", orderNo);
            }

            redisCartService.clearCart(userId);
            redisCartService.deleteOrderUserMapping(orderNo);
            log.info("Cleared Redis cart for user {} after failed payment", userId);
        }
    }

}
