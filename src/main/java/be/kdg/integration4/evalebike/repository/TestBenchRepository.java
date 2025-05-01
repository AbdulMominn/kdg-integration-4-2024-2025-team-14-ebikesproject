package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Status;
import be.kdg.integration4.evalebike.domain.TestBench;
import be.kdg.integration4.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Integer> {
//    Optional<TestBench> findByUser_IdAndVehicle_Id(Integer userId, Integer vehicleId);

    TestBench findTestBenchById(int id);

    List<TestBench> findTestBenchByUser_Id(int id);

    void deleteTestBenchById(int id);

    List<TestBench> findTestBenchesById(int id);

    TestBench findTestBenchByLocation(String location);

    TestBench findTestBenchesByUser(User user);

    List<TestBench> findAllByUser(User user);

    @Query("SELECT tb FROM TestBench tb " +
            "LEFT JOIN tb.user u " +
            "LEFT JOIN tb.test t " +
            "WHERE (:id IS NULL OR tb.id = :id) " +
            "AND (:location IS NULL OR LOWER(tb.location) LIKE LOWER(CAST(CONCAT('%', :location, '%') AS string)))" +
            "AND (:status IS NULL OR tb.status = :status) " +
            "AND (:userId IS NULL OR u.id = :userId) " +
            "AND (:testId IS NULL OR t.id = :testId)")
    List<TestBench> findTestBenchesByFilters(
            Integer id,
            String location,
            Status status,
            Integer userId,
            Integer testId
    );
}
