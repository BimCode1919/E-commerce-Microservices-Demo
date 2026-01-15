package org.overcode250204.paymentservice.kafka;

import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentEventProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void send(PaymentEvent event) {
        kafkaTemplate.send("payment-update-topic", event.getOrderNo(), event);
    }
}
