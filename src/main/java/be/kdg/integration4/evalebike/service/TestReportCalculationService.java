package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Test;
import be.kdg.integration4.evalebike.repository.TestReportRepository;
import be.kdg.integration4.evalebike.repository.TestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TestReportCalculationService {

    private final TestReportRepository testReportRepository;
    private final TestRepository testRepository;

    public TestReportCalculationService(TestReportRepository testReportRepository, TestRepository testRepository) {
        this.testReportRepository = testReportRepository;
        this.testRepository = testRepository;
    }

    @Transactional
    public Double getMaxEnginePower(int testReportId) {
        return testReportRepository.findMaxEnginePower(testReportId);
    }

    @Transactional
    public Double getMaxEngineTorque(int testReportId) {
        return testReportRepository.findMaxEngineTorque(testReportId);
    }

    @Transactional
    public Double getMaxWheelPower(int testReportId) {
        return testReportRepository.findMaxWheelPower(testReportId);
    }

    @Transactional
    public Double getAverageEnginePower(int testReportId) {
        return testReportRepository.findAverageEnginePower(testReportId);
    }

    @Transactional
    public Double calculateTemperatureRange(int testReportId) {
        Double maxTemperature = testReportRepository.findMaxTemperature(testReportId);
        Double minTemperature = testReportRepository.findMinTemperature(testReportId);
        if (maxTemperature != null && minTemperature != null) {
            return maxTemperature - minTemperature;
        } else {
            return null;
        }
    }

    @Transactional
    public Double findAvailableCapacity(int testReportId) {
        Double avgVoltage = testReportRepository.findAverageBatteryVoltage(testReportId);
        Double avgCurrent = testReportRepository.findAverageBatteryCurrent(testReportId);

        if (avgVoltage == null || avgCurrent == null) return 0.0;

        Optional<Test> testOpt = testRepository.findById(testReportId);
        if (testOpt.isEmpty()) return 0.0;

        Test test = testOpt.get();
        LocalDateTime start = test.getStartTimestamp().toLocalDateTime();
        LocalDateTime end = test.getEndTimestamp().toLocalDateTime();
        double durationHours = Duration.between(start, end).getSeconds() / 3600.0;

        return Math.round(avgVoltage * avgCurrent * durationHours * 100.0) / 100.0;
    }
}