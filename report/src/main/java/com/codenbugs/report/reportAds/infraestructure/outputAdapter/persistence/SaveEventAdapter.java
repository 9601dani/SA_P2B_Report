package com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence;

import com.codenbugs.report.reportAds.application.ports.output.SaveEventOutputPort;
import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.mapper.ReportEventMapper;
import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.repository.ReportEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SaveEventAdapter implements SaveEventOutputPort {

    private final ReportEventRepository repository;

    @Override
    public ReportEventDomainEntity save(ReportEventDomainEntity event) {
        var entity = ReportEventMapper.toEntity(event);
        return ReportEventMapper.toDomain(repository.save(entity));
    }
}
