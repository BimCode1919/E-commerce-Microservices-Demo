package org.overcode250204.orderservice_common.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PaymentDTO {
    private String paymentId;
    private String orderNo;
    private Long amount;
    private String currency;
    private String method;
    private String intent;
    private String description;
    private String status;
    private String cancelUrl;
    private String successUrl;
    private String payerId;
}

