package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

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
}
