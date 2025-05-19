package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.ErrorLog;
import be.kdg.integration4.evalebike.domain.ErrorSeverity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {
    public List<ErrorLog> findBySeverityInOrderByTimestampDesc(List<ErrorSeverity> severities);
}
