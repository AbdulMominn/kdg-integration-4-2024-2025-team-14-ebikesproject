package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.repository.TestReportRepository;
import be.kdg.integration4.evalebike.repository.TestRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class TestReportService {

    private static final Logger log = LoggerFactory.getLogger(TestReportService.class);
    private final TestReportRepository testReportRepository;
    private final TestRepository testRepository;
    private final LogService logService;
    private final UserService userService;

    public TestReportService(TestReportRepository testReportRepository, TestRepository testRepository, LogService logService, UserService userService) {
        this.testReportRepository = testReportRepository;
        this.testRepository = testRepository;
        this.logService = logService;
        this.userService = userService;
    }

    public void processCSV(MultipartFile file) throws IOException {
        logService.save(new Log("TestReportService.class",
                "CSV was processed into a new TestReport", LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));

        List<TestReport> testReports = new ArrayList<>();
        log.debug("Processing CSV file: {}", file.getOriginalFilename());
        String filename = file.getOriginalFilename();
        if (filename == null || !filename.contains("test-report-")) {
            log.error("Invalid filename format: {}", filename);
            throw new IllegalArgumentException("Filename must contain 'test-report-' followed by the externalTestId.");
        }
        String externalTestId = filename.replace("test-report-", "").replace(".csv", "").trim();
        log.debug("Extracted externalTestId: {}", externalTestId);
        Optional<Test> optionalTest = testRepository.findByExternalTestId(externalTestId);
        if (optionalTest.isEmpty()) {
            log.error("No Test found with externalTestId: {}", externalTestId);
            throw new IllegalArgumentException("No Test found with the provided externalTestId.");
        }
        Test test = optionalTest.get();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("timestamp")) continue;
                String[] fields = line.split(",");
                log.debug("Processing row: {}", line);
                try {
                    TestReport report = new TestReport();
                    report.setTimestamp(parseTimestamp(fields[0]));
                    report.setBatteryVoltage(Double.parseDouble(fields[1]));
                    report.setBatteryCurrent(Integer.parseInt(fields[2]));
                    report.setBatteryCapacity(Double.parseDouble(fields[3]));
                    report.setBatteryTemperatureCelsius(Double.parseDouble(fields[4]));
                    report.setChargeStatus(Integer.parseInt(fields[5]));
                    report.setAssistanceLevel(Integer.parseInt(fields[6]));
                    report.setTorqueCrankNm(Double.parseDouble(fields[7]));
                    report.setBikeWheelSpeedKmh(Double.parseDouble(fields[8]));
                    report.setCadanceRpm(Integer.parseInt(fields[9]));
                    report.setEngineRpm(Integer.parseInt(fields[10]));
                    report.setEnginePowerWatt(Double.parseDouble(fields[11]));
                    report.setWheelPowerWatt(Double.parseDouble(fields[12]));
                    report.setRollTorque(Double.parseDouble(fields[13]));
                    report.setLoadcellN(Double.parseDouble(fields[14]));
                    report.setRolHz(Double.parseDouble(fields[15]));
                    report.setHorizontalInclination(Double.parseDouble(fields[16]));
                    report.setVerticalInclination(Double.parseDouble(fields[17]));
                    report.setLoadPower(Integer.parseInt(fields[18]));
                    report.setStatusPlug(Boolean.parseBoolean(fields[19]));
                    report.setTest(test);
                    testReports.add(report);
                } catch (Exception e) {
                    log.error("Error processing row: {}", line, e);
                }
            }
            if (!testReports.isEmpty()) {
                log.debug("Saving {} reports to the database", testReports.size());
                testReportRepository.saveAll(testReports);
                log.info("Successfully saved {} test reports.", testReports.size());
            } else {
                log.warn("No valid reports to save.");
            }
        } catch (IOException e) {
            log.error("Error processing CSV file", e);
            throw new IOException("Error processing the CSV file", e);
        }
    }

    private Timestamp parseTimestamp(String csvTimestamp) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
            Date date = sdf.parse(csvTimestamp);
            return new Timestamp(date.getTime());
        } catch (Exception e) {
            log.error("Error parsing timestamp: " + csvTimestamp, e);
            throw new IllegalArgumentException("Invalid timestamp format: " + csvTimestamp, e);
        }
    }

    public List<TestReport> findReportsByVehicleId(int vehicleId) {
        return testReportRepository.findReportsByVehicleId(vehicleId);
    }

    @Transactional
    public Optional<TestReport> findReportById(int reportId) {
        TestReport testReport = testReportRepository.findById(reportId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Test Report not found"));

        testReport.getTest();
        testReport.getTest().getUserVehicle().getVehicle().getBrand();

        return Optional.of(testReport);
    }

    public Optional<TestReport> findByBikeIdAndReportId(int bikeId, int reportId) {
        return testReportRepository.findByBikeIdAndReportId(bikeId, reportId);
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
        System.out.println("maxTemperature: " + maxTemperature + "id" + testReportId);
        System.out.println("minTemperature: " + minTemperature + "id" + testReportId);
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

        if (avgVoltage == null || avgCurrent == null) {
            return 0.0;
        }
        Optional<Test> testOpt = testRepository.findById(testReportId);
        if (testOpt.isEmpty()) {
            return 0.0;
        }

        Test test = testOpt.get();
        LocalDateTime start = test.getStartTimestamp().toLocalDateTime();
        LocalDateTime end = test.getEndTimestamp().toLocalDateTime();

        double durationHours = Duration.between(start, end).getSeconds() / 3600.0;

        double capacity = avgVoltage * avgCurrent * durationHours;

        return Math.round(capacity * 100.0) / 100.0;
    }

    public List<TestReport> getReportsByTestId(int testId) {
        return testReportRepository.findAllByTestIdOrderByTimestampAsc(testId);
    }




}
