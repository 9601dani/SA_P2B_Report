package com.codenbugs.report.reportAds.application.ports.output;

import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;

public interface SaveEventOutputPort {
    ReportEventDomainEntity save(ReportEventDomainEntity event);
}
