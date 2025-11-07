package com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.repository;

import com.codenbugs.report.reportAds.infraestructure.outputAdapter.persistence.entity.ReportEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReportEventRepository extends JpaRepository<ReportEventEntity, UUID> {

}