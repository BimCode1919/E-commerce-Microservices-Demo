package org.overcode250204.paymentservice.kafka;

import com.paypal.api.payments.Payment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.overcode250204.orderservice_common.events.InventoryEvent;
import org.overcode250204.orderservice_common.events.OrderCancelledEvent;
import org.overcode250204.orderservice_common.events.OrderCreatedEvent;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.overcode250204.paymentservice.dtos.PaymentDTO;


import org.overcode250204.paymentservice.services.PaypalService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {

    @Value("${currency.rate.vnd-usd}")
    private Double vndUsdRate;

    @Value("${currency.paypal.redirect-success}")
    private String successUrl;

    @Value("${currency.paypal.redirect-cancel}")
    private String cancelUrl;

    private final PaypalService paypalService;
    private final PaymentEventProducer paymentEventProducer;
    private final KafkaTemplate<String, Object> orderKafkaTemplate;

    @KafkaListener(topics = { "inventory-update-topic" }, groupId = "payment-group")
    public void handleInventoryUpdateEvent(InventoryEvent inventoryEvent) {


        PaymentEvent paymentEvent = new PaymentEvent();
        paymentEvent.setOrderNo(inventoryEvent.getOrderNo());
        try {
           PaymentDTO paymentDTO = PaymentDTO.builder()
                   .orderNo(inventoryEvent.getOrderNo())
                   .amount(String.format("%.2f", inventoryEvent.getTotalAmount() / vndUsdRate))
                   .currency("USD")
                   .method("PAYPAL")
                   .intent("sale")
                   .description("Payment for order " + inventoryEvent.getOrderNo())
                   .cancelUrl(cancelUrl)
                   .successUrl(successUrl)
                   .build();

           PaymentDTO payment = paypalService.createPayment(paymentDTO);
           boolean paid = payment != null && payment.getPaymentId() != null;

           paymentEvent.setStatus(paid ? "PENDING" : "FAILED");
           paymentEvent.setMessage(paid ? "Payment processed successfully" : "Payment failed");

            paymentEventProducer.send(paymentEvent);

            if (!paid) {
                OrderCancelledEvent orderCancelEvent = new OrderCancelledEvent();
                orderCancelEvent.setOrderNo(inventoryEvent.getOrderNo());
                orderCancelEvent.setItems(inventoryEvent.getItems());
                orderCancelEvent.setReason("Payment failed");
                orderKafkaTemplate.send("order-cancel-topic",
                        inventoryEvent.getOrderNo(), orderCancelEvent);
            }
        } catch (Exception e) {
            paymentEvent.setStatus("FAILED");
            paymentEvent.setMessage(e.getMessage());
        }



    }

}
