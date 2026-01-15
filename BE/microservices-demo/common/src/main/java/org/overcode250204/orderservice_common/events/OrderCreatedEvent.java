package org.overcode250204.orderservice_common.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.overcode250204.orderservice_common.dtos.OrderItemDTO;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreatedEvent {
    private String orderNo;
    private String accountId;
    private String userId;
    private String status;
    private String currency;
    private List<OrderItemEvent> items;
    private Long totalAmount;
}