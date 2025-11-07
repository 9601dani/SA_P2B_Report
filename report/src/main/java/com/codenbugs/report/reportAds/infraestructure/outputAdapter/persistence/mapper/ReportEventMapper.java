package com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.mapper;

import com.codenbugs.report.reportAds.domain.ReportEventDomainEntity;
import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.entity.ReportEventEntity;

public class ReportEventMapper {


    public static ReportEventEntity toEntity(ReportEventDomainEntity domain) {
        return ReportEventEntity.builder()
                .id(domain.getId())
                .eventType(domain.getEventType())
                .timestamp(domain.getTimestamp())
                .payload(domain.getPayload())
                .build();
    }

    public static ReportEventDomainEntity toDomain(ReportEventEntity entity) {
        return ReportEventDomainEntity.builder()
                .id(entity.getId())
                .eventType(entity.getEventType())
                .timestamp(entity.getTimestamp())
                .payload(entity.getPayload())
                .build();
    }
}