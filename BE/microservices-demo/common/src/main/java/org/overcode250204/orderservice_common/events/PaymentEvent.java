package org.overcode250204.orderservice_common.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentEvent {
    private String orderNo;
    private String status;
    private String message;
    private Double amount;
}
