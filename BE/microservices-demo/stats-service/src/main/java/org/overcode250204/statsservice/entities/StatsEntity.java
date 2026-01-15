package org.overcode250204.statsservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "stat_table")
public class StatsEntity {
    @Id
    private Long id;

    private int totalOrders;

    private Double revenue;

    private LocalDateTime lastUpdated;

    public StatsEntity(Long id, int totalOrders, Double revenue) {
        this.id = id;
        this.totalOrders = totalOrders;
        this.revenue = revenue;
    }
}
