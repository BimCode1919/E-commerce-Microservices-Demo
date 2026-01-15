package org.overcode250204.productservice.services.implementations;

import lombok.RequiredArgsConstructor;


import lombok.extern.slf4j.Slf4j;
import org.overcode250204.orderservice_common.events.InventoryEvent;
import org.overcode250204.orderservice_common.events.OrderCancelledEvent;
import org.overcode250204.orderservice_common.events.OrderCreatedEvent;
import org.overcode250204.productservice.services.interfaces.OrderEventConsumerService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer{

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final OrderEventConsumerService orderEventConsumerService;


    @KafkaListener(topics = "order.created.topic", groupId = "product-service-group-v4")
    public void consumerOrderCreated(OrderCreatedEvent orderEvent) {

        InventoryEvent inventoryEvent = new InventoryEvent();
        inventoryEvent.setOrderNo(orderEvent.getOrderNo());
        inventoryEvent.setTotalAmount(orderEvent.getTotalAmount());
        inventoryEvent.setCurrency(orderEvent.getCurrency());
        inventoryEvent.setItems(orderEvent.getItems());

        try {
            boolean reserved = orderEventConsumerService.reserveStock(orderEvent.getItems());
            if (reserved) {
                inventoryEvent.setStatus("RESERVED");
                inventoryEvent.setMessage("Stock reserved successfully");
                kafkaTemplate.send("inventory-update-topic", orderEvent.getOrderNo(), inventoryEvent);
            } else {
                inventoryEvent.setStatus("FAILED");
                inventoryEvent.setMessage("Insufficient stock");
                log.info("Stock reservation failed for order: {}", orderEvent.getOrderNo());
            }
        } catch (Exception e) {
            inventoryEvent.setStatus("FAILED");
            inventoryEvent.setMessage(e.getMessage());
        }
        log.info("Received OrderCreatedEvent: {}", orderEvent.getOrderNo() + " Status: " + inventoryEvent.getStatus());

    }

    @KafkaListener(topics = "order-cancel-topic", groupId = "payment-group")
    public void consumerOrderCanceled(OrderCancelledEvent orderEvent) {
        InventoryEvent inventoryEvent = new InventoryEvent();
        inventoryEvent.setOrderNo(orderEvent.getOrderNo());


        try {
            orderEventConsumerService.releaseStock(orderEvent.getItems());
            inventoryEvent.setStatus("RELEASED");
            inventoryEvent.setMessage("Stock released successfully");
        } catch (Exception e) {
            inventoryEvent.setStatus("FAILED");
            inventoryEvent.setMessage(e.getMessage());
        }

        log.info("Received OrderCancelledEvent: {}", orderEvent);
    }


}
