package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test, Integer> {
    Optional<Test> findByExternalTestId(String externalTestId);
}
