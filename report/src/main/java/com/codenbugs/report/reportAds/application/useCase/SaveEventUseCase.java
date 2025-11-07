package com.codenbugs.report.reportAds.application.useCase;

import com.codenbugs.report.reportAds.application.ports.output.SaveEventOutputPort;
import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SaveEventUseCase {
    private final SaveEventOutputPort saveEventOutputPort;

    public ReportEventDomainEntity saveEvent(ReportEventDomainEntity event) {
        return saveEventOutputPort.save(event);
    }
}
