package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.TestReport;
import be.kdg.integration4.evalebike.service.TestReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/testreports")
public class TestReportController {
    private final TestReportService testReportService;

    public TestReportController(TestReportService testReportService) {
        this.testReportService = testReportService;
    }

    @GetMapping("/{testId}/chart")
    public ResponseEntity<List<Map<String, Object>>> getChartData(@PathVariable int testId) {
        List<TestReport> reports = testReportService.getReportsByTestId(testId);
        List<Map<String, Object>> result = reports.stream().map(report -> {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("timestamp", report.getTimestamp());
            data.put("batteryCapacity", report.getBatteryCapacity());
            data.put("batteryCurrent", report.getBatteryCurrent());
            data.put("batteryTemperatureCelsius", report.getBatteryTemperatureCelsius());
            data.put("batteryVoltage", report.getBatteryVoltage());
            data.put("bikeWheelSpeedKmh", report.getBikeWheelSpeedKmh());
            data.put("cadanceRpm", report.getCadanceRpm());
            data.put("enginePowerWatt", report.getEnginePowerWatt());
            data.put("engineRpm", report.getEngineRpm());
            data.put("horizontalInclination", report.getHorizontalInclination());
            data.put("loadPower", report.getLoadPower());
            data.put("loadcellN", report.getLoadcellN());
            data.put("rolHz", report.getRolHz());
            data.put("rollTorque", report.getRollTorque());
            data.put("torqueCrankNm", report.getTorqueCrankNm());
            data.put("verticalInclination", report.getVerticalInclination());
            data.put("wheelPowerWatt", report.getWheelPowerWatt());
            return data;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}
