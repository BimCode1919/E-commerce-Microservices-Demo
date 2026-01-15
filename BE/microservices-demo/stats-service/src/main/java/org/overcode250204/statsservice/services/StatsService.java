package org.overcode250204.statsservice.services;

import org.overcode250204.statsservice.dtos.StatsDTO;
import org.overcode250204.statsservice.entities.StatsEntity;

public interface StatsService {
    StatsDTO getStats();
    StatsDTO restartStats();
}
