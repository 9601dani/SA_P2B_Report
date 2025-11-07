package com.codenbugs.report.reportAds.application.ports.input;

import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;

import java.util.List;

public interface GetEventsInputPort {
    List<ReportEventDomainEntity> getAllEvents();
}
