package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.TestMetricsDTO;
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

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TestReportService {

    private static final Logger log = LoggerFactory.getLogger(TestReportService.class);
    private final TestReportRepository testReportRepository;
    private final TestRepository testRepository;
    private final LogService logService;
    private final UserService userService;
    private final UserVehicleService userVehicleService;
    private final TestReportCalculationService testReportCalculationService;


    public TestReportService(TestReportRepository testReportRepository, TestRepository testRepository, LogService logService, UserService userService, UserVehicleService userVehicleService, TestReportCalculationService testReportCalculationService) {
        this.testReportRepository = testReportRepository;
        this.testRepository = testRepository;
        this.logService = logService;
        this.userService = userService;
        this.userVehicleService = userVehicleService;
        this.testReportCalculationService = testReportCalculationService;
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



    @Transactional
    public Optional<TestReport> findReportById(int reportId) {
        TestReport testReport = testReportRepository.findById(reportId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Test Report not found"));

        testReport.getTest();
        testReport.getTest().getUserVehicle().getVehicle().getBrand();

        return Optional.of(testReport);
    }

    public List<TestMetricsDTO> generateTestMetricsForUserVehicle(int userVehicleId) {
        UserVehicle userVehicle = userVehicleService.findById(userVehicleId);
        Vehicle vehicle = userVehicle.getVehicle();
        List<Test> tests = testReportRepository.findTestsAndReportsByUserVehicleId(userVehicleId);


        List<TestMetricsDTO> dtos = new ArrayList<>();

        for (Test test : tests) {
            int testId = test.getId();

            double maxEnginePower = testReportCalculationService.getMaxEnginePower(testId);
            double enginePowerDeviation = calculateDeviation(vehicle.getEnginePowerMax(), maxEnginePower);

            double maxEngineTorque = testReportCalculationService.getMaxEngineTorque(testId);
            double engineTorqueDeviation = calculateDeviation(vehicle.getEngineTorque(), maxEngineTorque);

            double maxWheelPower = testReportCalculationService.getMaxWheelPower(testId);
            double wheelPowerDeviation = calculateDeviation(vehicle.getWheelPowerWatt(), maxWheelPower);

            double avgDeviation = (enginePowerDeviation + engineTorqueDeviation + wheelPowerDeviation) / 3;
            int testProcedureOverviewScore = (int) Math.round(100 - avgDeviation);

            double averageEnginePower = testReportCalculationService.getAverageEnginePower(testId);
            Double temperatureRange = testReportCalculationService.calculateTemperatureRange(testId);
            double availableCapacity = testReportCalculationService.findAvailableCapacity(testId);

            double batteryHealth = 0.0;
            int batteryHealthScore = 0;
            if (vehicle.getBatteryCapacity() > 0) {
                batteryHealth = (availableCapacity / vehicle.getBatteryCapacity()) * 100;
                batteryHealth = Math.round(batteryHealth * 100.0) / 100.0;
                batteryHealthScore = (int) Math.round(batteryHealth);
            }
            TestMetricsDTO dto = new TestMetricsDTO();
            dto.setTestId(testId);
            dto.setStartTimestamp(test.getStartTimestamp().toLocalDateTime());
            dto.setMaxEnginePower(maxEnginePower);
            dto.setEnginePowerDeviation(enginePowerDeviation);
            dto.setMaxEngineTorque(maxEngineTorque);
            dto.setEngineTorqueDeviation(engineTorqueDeviation);
            dto.setMaxWheelPower(maxWheelPower);
            dto.setMaxWheelPowerDeviation(wheelPowerDeviation);
            dto.setAverageEnginePower(averageEnginePower);
            dto.setTemperatureRange(temperatureRange != null ? temperatureRange : 0);
            dto.setTestProcedureOverviewScore(testProcedureOverviewScore);
            dto.setAvailableCapacity(availableCapacity);
            dto.setBatteryHealth(batteryHealth);
            dto.setBatteryHealthScore(batteryHealthScore);
            dtos.add(dto);
        }

        return dtos;
    }

    private double calculateDeviation(double original, double measured) {
        if (original == 0) return 0.0;
        return Math.round(((original - measured) / original) * 10000.0) / 100.0;
    }

    public List<TestReport> getReportsByTestId(int testId) {
        return testReportRepository.findAllByTestIdOrderByTimestampAsc(testId);
    }

    @Transactional
    public TestMetricsDTO generateTestMetricsForSingleTest(int testId) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found with ID: " + testId));
        UserVehicle uv  = test.getUserVehicle();
        Vehicle vehicle = uv.getVehicle();

        double maxEnginePower = testReportCalculationService.getMaxEnginePower(testId);
        double enginePowerDeviation = calculateDeviation(vehicle.getEnginePowerMax(), maxEnginePower);

        double maxEngineTorque = testReportCalculationService.getMaxEngineTorque(testId);
        double engineTorqueDeviation = calculateDeviation(vehicle.getEngineTorque(), maxEngineTorque);

        double maxWheelPower = testReportCalculationService.getMaxWheelPower(testId);
        double wheelPowerDeviation = calculateDeviation(vehicle.getWheelPowerWatt(), maxWheelPower);

        double avgDeviation = (enginePowerDeviation + engineTorqueDeviation + wheelPowerDeviation) / 3;
        int testProcedureOverviewScore = (int) Math.round(100 - avgDeviation);

        double averageEnginePower = testReportCalculationService.getAverageEnginePower(testId);
        Double temperatureRange = testReportCalculationService.calculateTemperatureRange(testId);
        double availableCapacity = testReportCalculationService.findAvailableCapacity(testId);

        double batteryHealth = 0.0;
        int batteryHealthScore = 0;
        if (vehicle.getBatteryCapacity() > 0) {
            batteryHealth = (availableCapacity / vehicle.getBatteryCapacity()) * 100;
            batteryHealth = Math.round(batteryHealth * 100.0) / 100.0;
            batteryHealthScore = (int) Math.round(batteryHealth);
        }

        TestMetricsDTO dto = new TestMetricsDTO();
        dto.setTestId(testId);
        dto.setStartTimestamp(test.getStartTimestamp().toLocalDateTime());
        dto.setMaxEnginePower(maxEnginePower);
        dto.setEnginePowerDeviation(enginePowerDeviation);
        dto.setMaxEngineTorque(maxEngineTorque);
        dto.setEngineTorqueDeviation(engineTorqueDeviation);
        dto.setMaxWheelPower(maxWheelPower);
        dto.setMaxWheelPowerDeviation(wheelPowerDeviation);
        dto.setAverageEnginePower(averageEnginePower);
        dto.setTemperatureRange(temperatureRange != null ? temperatureRange : 0);
        dto.setTestProcedureOverviewScore(testProcedureOverviewScore);
        dto.setAvailableCapacity(availableCapacity);
        dto.setBatteryHealth(batteryHealth);
        dto.setBatteryHealthScore(batteryHealthScore);

        return dto;
    }

}
