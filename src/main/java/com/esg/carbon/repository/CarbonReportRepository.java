package com.esg.carbon.repository;

import com.esg.carbon.model.CarbonReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CarbonReportRepository extends JpaRepository<CarbonReport, Long> {
    List<CarbonReport> findByCompanyId(Long companyId);
}
