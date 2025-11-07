package com.codenbugs.report.reportAds.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportEventDomainEntity {
    private UUID id;
    private String eventType;
    private Instant timestamp;
    private String payload;
}
