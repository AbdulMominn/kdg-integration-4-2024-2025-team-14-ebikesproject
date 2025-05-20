package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Status;
import be.kdg.integration4.evalebike.domain.Test;
import be.kdg.integration4.evalebike.domain.TestType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test, Integer> {
    Optional<Test> findByExternalTestId(String externalTestId);

    @Query("SELECT t FROM Test t WHERE " +
            "(:testId IS NULL OR t.id = :testId) AND " +
            "(:externalTestId IS NULL OR LOWER(t.externalTestId) LIKE LOWER(CAST(CONCAT('%', :externalTestId, '%') AS string))) AND " +
//            "(:startTimestamp IS NULL OR t.startTimestamp >= cast( :startTimestamp AS timestamp )) AND " +
//            "(:endTimestamp IS NULL OR t.endTimestamp <= cast( :endTimestamp AS TIMESTAMP )) AND " +
            "(:testType IS NULL OR t.testType = :testType) AND " +
            "(:status IS NULL OR t.status = :status) AND " +
            "(:testBenchId IS NULL OR t.testbench.id = :testBenchId)")
    List<Test> findTestsByFilters(
            Integer testId,
            String externalTestId,
            Timestamp startTimestamp,
            Timestamp endTimestamp,
            TestType testType,
            Status status,
            Integer testBenchId
    );

    List<Test> findTestByUserVehicle_Id(int userVehicleId);

}
