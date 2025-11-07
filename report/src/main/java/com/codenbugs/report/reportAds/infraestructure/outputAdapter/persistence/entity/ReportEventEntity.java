package com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "report_events")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportEventEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String eventType;

    @Column(nullable = false)
    private Instant timestamp;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String payload;
}
