package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepository extends JpaRepository<Test, Integer> {
}
