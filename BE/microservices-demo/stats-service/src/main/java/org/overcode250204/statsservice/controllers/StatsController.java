package org.overcode250204.statsservice.controllers;

import lombok.RequiredArgsConstructor;
import org.overcode250204.statsservice.base.BaseResponse;
import org.overcode250204.statsservice.dtos.StatsDTO;
import org.overcode250204.statsservice.entities.StatsEntity;
import org.overcode250204.statsservice.services.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stats")
@RequiredArgsConstructor
public class StatsController {
    private final StatsService statsService;

    @GetMapping
    public BaseResponse<StatsDTO> getStats() {
        StatsDTO data = statsService.getStats();
        return new BaseResponse<>(HttpStatus.OK.value(), "Get stats successful", data);
    }

    @PostMapping
    public BaseResponse<StatsDTO> restartStats() {
        StatsDTO data = statsService.restartStats();
        return new BaseResponse<>(HttpStatus.OK.value(), "Restart stats successful", data);
    }

}
