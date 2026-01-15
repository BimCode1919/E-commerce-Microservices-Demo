package org.overcode250204.orderservice_common.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderPaidEvent {
    private String orderId;
    private long amount;
    private String paymentId;
    private LocalDate paidDate;
}