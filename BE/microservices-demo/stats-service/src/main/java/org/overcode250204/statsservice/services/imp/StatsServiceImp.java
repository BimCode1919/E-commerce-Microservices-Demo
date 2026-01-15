package org.overcode250204.statsservice.services.imp;

import lombok.RequiredArgsConstructor;
import org.overcode250204.statsservice.dtos.StatsDTO;
import org.overcode250204.statsservice.entities.StatsEntity;
import org.overcode250204.statsservice.repositories.StatsRepository;
import org.overcode250204.statsservice.services.StatsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatsServiceImp implements StatsService {

    private final StatsRepository statsRepository;

    @Override
    public StatsDTO getStats() {
        return mapToDTO(statsRepository.findById(1L).isPresent() ? statsRepository.findById(1L).get() : null);
    }

    @Override
    public StatsDTO restartStats() {
        StatsEntity statsEntity = new StatsEntity(1L, 0, 0.0);
        return mapToDTO(statsRepository.save(statsEntity));
    }

    private StatsDTO mapToDTO(StatsEntity statsEntity) {
        StatsDTO dto = new StatsDTO();
        dto.setId(statsEntity.getId());
        dto.setRevenue(statsEntity.getRevenue());
        dto.setLastUpdated(statsEntity.getLastUpdated());
        dto.setTotalOrders(statsEntity.getTotalOrders());
        return dto;
    }

}
