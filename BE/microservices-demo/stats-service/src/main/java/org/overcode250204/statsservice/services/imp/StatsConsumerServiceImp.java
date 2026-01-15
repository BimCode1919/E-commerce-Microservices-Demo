package org.overcode250204.statsservice.services.imp;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.overcode250204.orderservice_common.events.OrderCreatedEvent;
import org.overcode250204.orderservice_common.events.OrderEvent;
import org.overcode250204.orderservice_common.events.OrderPaidEvent;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.overcode250204.statsservice.entities.StatsEntity;
import org.overcode250204.statsservice.repositories.StatsRepository;
import org.overcode250204.statsservice.services.StatsConsumerService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class StatsConsumerServiceImp implements StatsConsumerService {
    private final StatsRepository statsRepository;

    @KafkaListener(topics = "order.created.topic", groupId = "stats-group")
    @Override
    public void handleOrder(OrderCreatedEvent event) {
        StatsEntity stats = statsRepository.findById(1L).orElse(new  StatsEntity(1L, 0, 0.0));
        stats.setTotalOrders(stats.getTotalOrders() + 1);
        statsRepository.save(stats);
    }

    @KafkaListener(topics = "payment-update-topic", groupId = "stats-group")
    @Override
    public void handlePayment(PaymentEvent event) {
        StatsEntity stats = statsRepository.findById(1L).orElse(new StatsEntity(1L,0,0.0));
        if (event.getStatus().equals("PAID")) {
            log.info("Revenue, revenue = {}", stats.getRevenue());
            stats.setRevenue(event.getAmount());
            statsRepository.save(stats);
            log.info("Revenue updated, new revenue = {}", stats.getRevenue());
        } else if (event.getStatus().equals("FAILED")) {
            log.warn("Payment failed for order {}", event.getOrderNo());
        }
    }
}
