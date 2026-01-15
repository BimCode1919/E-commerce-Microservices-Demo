package org.overcode250204.paymentservice.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity(name = "payment_table")
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String orderNo;

    private String paymentId;

    private String payerId;

    private String token;

    private Double amount;

    private String currency;

    private String status;

    private String approvalUrl;

    private String description;

}
