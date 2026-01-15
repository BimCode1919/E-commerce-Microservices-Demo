package org.overcode250204.statsservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StatsDTO {private Long id;

    private int totalOrders;

    private Double revenue;

    private LocalDateTime lastUpdated;
}
