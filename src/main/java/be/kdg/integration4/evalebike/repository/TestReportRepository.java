package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestReportRepository extends JpaRepository<TestReport, Integer> {
}
