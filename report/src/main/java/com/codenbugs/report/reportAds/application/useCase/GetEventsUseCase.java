package com.codenbugs.report.reportAds.application.useCase;


import com.codenbugs.report.reportAds.application.ports.output.SaveEventOutputPort;
import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.mapper.ReportEventMapper;
import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.repository.ReportEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetEventsUseCase {
    private final ReportEventRepository reportEventRepository;

    public List<ReportEventDomainEntity> getAllEvents() {
        return reportEventRepository.findAll()
                .stream()
                .map(ReportEventMapper::toDomain)
                .toList();
    }
}
