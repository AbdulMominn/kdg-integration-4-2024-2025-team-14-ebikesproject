package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.TestBench;
import be.kdg.integration4.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Integer> {
    Optional<TestBench> findByUser_IdAndVehicle_Id(Integer userId, Integer vehicleId);

    TestBench findTestBenchById(int id);


    void deleteTestBenchById(int id);

    TestBench findTestBenchByLocation(String location);

    TestBench findTestBenchesByUser(User user);

    List<TestBench> findAllByUser(User user);
}
