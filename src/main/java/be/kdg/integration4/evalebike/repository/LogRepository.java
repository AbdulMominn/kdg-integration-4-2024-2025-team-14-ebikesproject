package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Log;
import be.kdg.integration4.evalebike.domain.LogSeverity;
import be.kdg.integration4.evalebike.domain.LogType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LogRepository extends JpaRepository<Log, Long> {
    public List<Log> findByTimestamp(LocalDateTime timestamp);
    public List<Log> findBySeverityInOrderByTimestampDesc(List<LogSeverity> severities);
    public List<Log> findAllByOrderByTimestampDesc();
    public List<Log> findByTypeInOrderByTimestampDesc(List<LogType> logTypes);
}
