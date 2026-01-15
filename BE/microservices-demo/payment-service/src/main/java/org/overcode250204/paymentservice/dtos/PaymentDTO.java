package org.overcode250204.paymentservice.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PaymentDTO {
    private String paymentId;
    private String orderNo;
    private String amount;
    private String currency;
    private String token;
    private String method;
    private String intent;
    private String description;
    private String status;
    private String cancelUrl;
    private String successUrl;
    private String payerId;
    private String approvalUrl;
}
