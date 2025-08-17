package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Test;
import be.kdg.integration4.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestReportRepository extends JpaRepository<TestReport, Integer> {

    @Query("SELECT MAX(tr.enginePowerWatt) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findMaxEnginePower(@Param("testReportId") int testReportId);

    @Query("SELECT MAX(tr.rollTorque) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findMaxEngineTorque(@Param("testReportId") int testReportId);

    @Query("SELECT MAX(tr.wheelPowerWatt) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findMaxWheelPower(@Param("testReportId") int testReportId);

    @Query("SELECT AVG(tr.enginePowerWatt) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findAverageEnginePower(@Param("testReportId") int testReportId);

    @Query("SELECT MAX(tr.batteryTemperatureCelsius) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findMaxTemperature(@Param("testReportId") int testReportId);

    @Query("SELECT MIN(tr.batteryTemperatureCelsius) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findMinTemperature(@Param("testReportId") int testReportId);



    //Finding test and report by vehicle id
    @Query("""
                SELECT t FROM Test t
                JOIN t.testReports tr
                JOIN t.userVehicle uv
                WHERE uv.id = :userVehicleId
            
            """)
    List<Test> findTestsAndReportsByUserVehicleId(@Param("userVehicleId") int userVehicleId);

    @Query("SELECT AVG(tr.batteryVoltage) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findAverageBatteryVoltage(@Param("testReportId") int testReportId);

    @Query("SELECT AVG(tr.batteryCurrent) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findAverageBatteryCurrent(@Param("testReportId") int testReportId);

    @Query("SELECT tr FROM TestReport tr WHERE tr.test.id = :testId ORDER BY tr.timestamp ASC")
    List<TestReport> findAllByTestIdOrderByTimestampAsc(@Param("testId") int testId);

}
