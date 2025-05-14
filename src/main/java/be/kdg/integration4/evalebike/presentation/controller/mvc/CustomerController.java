package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.Test;
import be.kdg.integration4.evalebike.domain.TestReport;
import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.TestMetricsDTO;
import be.kdg.integration4.evalebike.repository.TestReportRepository;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.service.TestReportService;
import be.kdg.integration4.evalebike.service.UserService;
import be.kdg.integration4.evalebike.service.UserVehicleService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final UserService userService;
    private final VehicleService vehicleService;
    private final UserVehicleService userVehicleService;
    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
    private final UserRepository userRepository;
    private final TestReportService testReportService;
    private final TestReportRepository testReportRepository;

    public CustomerController(UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, UserRepository userRepository, TestReportService testReportService, TestRepository testRepository, TestReportRepository testReportRepository) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.userRepository = userRepository;
        this.testReportService = testReportService;
        this.testReportRepository = testReportRepository;
    }

    @GetMapping("customerDashboard")
    public String customerDashboard(@AuthenticationPrincipal CustomUserDetails customUserDetails, Model model) {
        int id = customUserDetails.getId();
        System.out.println(id);
        List<UserVehicle> userVehicles = userVehicleService.getVehiclesByUserId(id);
        model.addAttribute("userDetails", customUserDetails);
        model.addAttribute("userVehicles", userVehicles);
        return "customer/customerDashboard";
    }

//
//@GetMapping("report/{id}")
//public String report(@PathVariable int id, Model model) {
//    System.out.println("id: " + id);
//    UserVehicle userVehicle = userVehicleService.findByVehicleId(id);
//    Vehicle vehicle = userVehicle.getVehicle();
//    System.out.println("id: " + id);
//        model.addAttribute("vehicle", userVehicle.getVehicle());
//        model.addAttribute("userVehicle", userVehicle);
//    List<Test> tests = testReportRepository.findTestsAndReportsByVehicleId(id);
//    System.out.println( "total tests "+tests.size());
//
//
//    model.addAttribute("tests", tests);
//    for (Test test : tests) {
//        int testId = test.getId();
//        System.out.println(testId);
//        double maxEnginePower = testReportService.getMaxEnginePower(testId);
//        model.addAttribute("maxEnginePower", maxEnginePower);
//        double originalEnginePower = userVehicle.getVehicle().getEnginePowerMax();
//        double deviationPower = ((originalEnginePower - maxEnginePower) / originalEnginePower) * 100;
//        double roundedPowerRounded = Math.round(deviationPower * 100.0) / 100.0;
//        model.addAttribute("enginePowerDeviation", roundedPowerRounded);
//        double maxEngineTorque= testReportService.getMaxEngineTorque(testId);
//        model.addAttribute("maxEngineTorque", maxEngineTorque);
//        double orignalEngineTorque = userVehicle.getVehicle().getEngineTorque();
//        double deviationTorque=((orignalEngineTorque-maxEngineTorque)/orignalEngineTorque) * 100;
//        double roundedTorque = Math.round(deviationTorque* 100.0) / 100.0;
//        model.addAttribute("engineTorqueDeviation", roundedTorque);
//        double maxWheelPower = testReportService.getMaxWheelPower(testId);
//        model.addAttribute("maxWheelPower", maxWheelPower);
//        double originalMaxWheel=userVehicle.getVehicle().getWheelPowerWatt();
//        double deviationMaxWheel=((originalMaxWheel-maxWheelPower)/originalMaxWheel) * 100;
//        double roundedMaxWheel=Math.round(deviationMaxWheel*100)/100;
//        model.addAttribute("maxWheelPowerDeviation", roundedMaxWheel);
//        double averageDeviation = (roundedPowerRounded + roundedTorque + roundedMaxWheel) / 3;
//        double generalScore = 100 - averageDeviation;
//        double roundedScore = Math.round(generalScore * 100.0) / 100.0;
//        model.addAttribute("testProcedureOverviewScore", roundedScore);
//        double averageEnginePower = testReportService.getAverageEnginePower(testId);
//        model.addAttribute("averageEnginePower", averageEnginePower);
//        Double temperatureRange = testReportService.calculateTemperatureRange(testId);
//        model.addAttribute("temperatureRange", temperatureRange);
//
//        double availableCapacity = testReportRepository.findAvailableCapacity(testId);
//        double batteryHealth = testReportRepository.findBatteryHealth(testId);
//        double batteryHealthScore = testReportRepository.findBatteryHealthScore(testId);
//
//        model.addAttribute("testId", testId);
//        model.addAttribute("availableCapacity", availableCapacity);
//        model.addAttribute("batteryHealth", batteryHealth);
//        model.addAttribute("batteryHealthScore", batteryHealthScore);
//
//
//    }
//
//
//    return "customer/report";
//}

    @GetMapping("report/{id}")
    public String report(@PathVariable int id, Model model) {
        System.out.println("id: " + id);
        UserVehicle userVehicle = userVehicleService.findByVehicleId(id);
        Vehicle vehicle = userVehicle.getVehicle();
        System.out.println("id: " + id);
        model.addAttribute("vehicle", userVehicle.getVehicle());
        model.addAttribute("userVehicle", userVehicle);
        List<Test> tests = testReportRepository.findTestsAndReportsByVehicleId(id);
        System.out.println( "total tests "+tests.size());

        List<TestMetricsDTO> testMetricsList = new ArrayList<>();

        model.addAttribute("testMetricsList", testMetricsList);
        model.addAttribute("tests", tests);
        for (Test test : tests) {
            int testId = test.getId();

            double maxEnginePower = testReportService.getMaxEnginePower(testId);
            double originalEnginePower = vehicle.getEnginePowerMax();
            double enginePowerDeviation = Math.round(((originalEnginePower - maxEnginePower) / originalEnginePower) * 10000.0) / 100.0;

            double maxEngineTorque = testReportService.getMaxEngineTorque(testId);
            double originalTorque = vehicle.getEngineTorque();
            double engineTorqueDeviation = Math.round(((originalTorque - maxEngineTorque) / originalTorque) * 10000.0) / 100.0;

            double maxWheelPower = testReportService.getMaxWheelPower(testId);
            double originalWheelPower = vehicle.getWheelPowerWatt();
            double maxWheelPowerDeviation = Math.round(((originalWheelPower - maxWheelPower) / originalWheelPower) * 10000.0) / 100.0;

            double averageDeviation = (enginePowerDeviation + engineTorqueDeviation + maxWheelPowerDeviation) / 3;
            int testProcedureOverviewScore = (int)Math.round(100 - averageDeviation);

            double averageEnginePower = testReportService.getAverageEnginePower(testId);
            Double temperatureRange = testReportService.calculateTemperatureRange(testId);

            double availableCapacity = testReportService.findAvailableCapacity(testId);
            double originalCapacity = vehicle.getBatteryCapacity();

            double batteryHealth = 0.0;
            int batteryHealthScore =0;
            if (originalCapacity > 0) {
                batteryHealth = (availableCapacity / originalCapacity) * 100;
                batteryHealth = Math.round(batteryHealth * 100.0) / 100.0; // round to 2 decimal places
                batteryHealthScore = (int) Math.round(batteryHealth);

            }
            TestMetricsDTO testMetricsDTO = new TestMetricsDTO();
            testMetricsDTO.setTestId(test.getId());
            testMetricsDTO.setStartTimestamp(test.getStartTimestamp().toLocalDateTime());

            TestMetricsDTO dto = new TestMetricsDTO();
            dto.setTestId(testId);
            dto.setMaxEnginePower(maxEnginePower);
            dto.setEnginePowerDeviation(enginePowerDeviation);
            dto.setMaxEngineTorque(maxEngineTorque);
            dto.setEngineTorqueDeviation(engineTorqueDeviation);
            dto.setMaxWheelPower(maxWheelPower);
            dto.setMaxWheelPowerDeviation(maxWheelPowerDeviation);
            dto.setAverageEnginePower(averageEnginePower);
            dto.setTemperatureRange(temperatureRange != null ? temperatureRange : 0);
            dto.setTestProcedureOverviewScore(testProcedureOverviewScore);
            dto.setAvailableCapacity(availableCapacity);
            dto.setBatteryHealth(batteryHealth);
            dto.setBatteryHealthScore(batteryHealthScore);

            testMetricsList.add(dto);
        }
        model.addAttribute("testMetrics", testMetricsList);
        return "customer/report";
}}
