package com.codenbugs.report.reportAds.infraestructure.inputAdapter.rest;

import com.codenbugs.report.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.report.reportAds.application.useCase.GetEventsUseCase;
import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/events")
@WebAdapter
@RequiredArgsConstructor
public class ReportEventController {

    private final GetEventsUseCase getEventsUseCase;

    @GetMapping
    public List<ReportEventDomainEntity> getAllEvents() {
        return getEventsUseCase.getAllEvents();
    }
}
