package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {
}
