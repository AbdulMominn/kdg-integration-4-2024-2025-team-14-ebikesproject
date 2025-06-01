package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Test;
import be.kdg.integration4.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public interface TestReportRepository extends JpaRepository<TestReport, Integer> {

    @Query("SELECT tr FROM TestReport tr " +
            "JOIN tr.test t " +
            "WHERE (:reportId IS NULL OR tr.id = :reportId) " +
            "AND (:timestamp IS NULL OR tr.timestamp = :timestamp) " +
            "AND (:batteryVoltage IS NULL OR tr.batteryVoltage = :batteryVoltage) " +
            "AND (:batteryCurrent IS NULL OR tr.batteryCurrent = :batteryCurrent) " +
            "AND (:batteryCapacity IS NULL OR tr.batteryCapacity = :batteryCapacity) " +
            "AND (:batteryTemperatureCelsius IS NULL OR tr.batteryTemperatureCelsius = :batteryTemperatureCelsius) " +
            "AND (:chargeStatus IS NULL OR tr.chargeStatus = :chargeStatus) " +
            "AND (:assisstanceLevel IS NULL OR tr.assistanceLevel = :assisstanceLevel) " +
            "AND (:torqueCrankNm IS NULL OR tr.torqueCrankNm = :torqueCrankNm) " +
            "AND (:bikeWheelSpeedKmh IS NULL OR tr.bikeWheelSpeedKmh = :bikeWheelSpeedKmh) " +
            "AND (:cadanceRpm IS NULL OR tr.cadanceRpm = :cadanceRpm) " +
            "AND (:engineRpm IS NULL OR tr.engineRpm = :engineRpm) " +
            "AND (:enginePowerWatt IS NULL OR tr.enginePowerWatt = :enginePowerWatt) " +
            "AND (:wheelPowerWatt IS NULL OR tr.wheelPowerWatt = :wheelPowerWatt) " +
            "AND (:rollTorque IS NULL OR tr.rollTorque = :rollTorque) " +
            "AND (:loadcellN IS NULL OR tr.loadcellN = :loadcellN) " +
            "AND (:rolHz IS NULL OR tr.rolHz = :rolHz) " +
            "AND (:horizontalInclination IS NULL OR tr.horizontalInclination = :horizontalInclination) " +
            "AND (:verticalInclination IS NULL OR tr.verticalInclination = :verticalInclination) " +
            "AND (:loadPower IS NULL OR tr.loadPower = :loadPower) " +
            "AND (:statusPlug IS NULL OR tr.statusPlug = :statusPlug) " +
            "AND (:testId IS NULL OR t.id = :testId)")
    List<TestReport> findTestReportsByFilters(
            Integer reportId,
            Timestamp timestamp,
            Integer batteryVoltage,
            Integer batteryCurrent,
            Double batteryCapacity,
            Integer batteryTemperatureCelsius,
            Integer chargeStatus,
            Integer assisstanceLevel,
            Double torqueCrankNm,
            Double bikeWheelSpeedKmh,
            Integer cadanceRpm,
            Integer engineRpm,
            Integer enginePowerWatt,
            Integer wheelPowerWatt,
            Integer rollTorque,
            Double loadcellN,
            Double rolHz,
            Double horizontalInclination,
            Double verticalInclination,
            Integer loadPower,
            Boolean statusPlug,
            Integer testId
    );

    @Query(value = """
    SELECT tr.*
    FROM testreports tr
    JOIN  tests t ON tr.test_id = t.test_id
    JOIN uservehicles uv ON t.uservehicle_id = uv.uservehicle_id
    WHERE uv.vehicle_id = :vehicleId
    ORDER BY tr.timestamp DESC
""", nativeQuery = true)
    List<TestReport> findReportsByVehicleId(@Param("vehicleId") int vehicleId);

    @Query("SELECT tr FROM TestReport tr " +
            "JOIN FETCH tr.test t " +
            "JOIN FETCH t.userVehicle uv " +
            "JOIN FETCH uv.vehicle v " +
            "WHERE v.id = :bikeId AND tr.id = :reportId")
    Optional<TestReport> findByBikeIdAndReportId(@Param("bikeId") int bikeId, @Param("reportId") int reportId);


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
                JOIN uv.vehicle v
                WHERE v.id = :vehicleId
            
            """)
    List<Test> findTestsAndReportsByVehicleId(@Param("vehicleId") int vehicleId);

    @Query("SELECT AVG(tr.batteryVoltage) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findAverageBatteryVoltage(@Param("testReportId") int testReportId);

    @Query("SELECT AVG(tr.batteryCurrent) FROM TestReport tr WHERE tr.test.id = :testReportId")
    Double findAverageBatteryCurrent(@Param("testReportId") int testReportId);

    @Query("SELECT tr FROM TestReport tr WHERE tr.test.id = :testId ORDER BY tr.timestamp ASC")
    List<TestReport> findAllByTestIdOrderByTimestampAsc(@Param("testId") int testId);








}

