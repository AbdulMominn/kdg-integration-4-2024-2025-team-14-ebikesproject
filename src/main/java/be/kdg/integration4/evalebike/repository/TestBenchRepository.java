package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.TestBench;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TestBenchRepository extends JpaRepository<TestBench, Integer> {
}
