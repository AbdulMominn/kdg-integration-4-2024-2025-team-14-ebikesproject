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
import be.kdg.integration4.evalebike.service.*;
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

    private final UserVehicleService userVehicleService;
    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
    private final TestReportService testReportService;
    private final TestReportRepository testReportRepository;

    public CustomerController(UserVehicleService userVehicleService, TestReportService testReportService, TestReportRepository testReportRepository) {
        this.userVehicleService = userVehicleService;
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

    @GetMapping("report/{id}")
    public String report(@PathVariable int id, Model model) {
        UserVehicle userVehicle = userVehicleService.findById(id);
        System.out.println(userVehicle.getId());
        Vehicle vehicle = userVehicle.getVehicle();
        System.out.println(vehicle.getId());
        List<Test> tests = testReportRepository.findTestsAndReportsByUserVehicleId(id);
        tests.forEach(test -> {
            System.out.println();
        });
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("userVehicle", userVehicle);
        model.addAttribute("tests", tests);
        List<TestMetricsDTO> testMetricsList = testReportService.generateTestMetricsForUserVehicle(id);
        model.addAttribute("testMetrics", testMetricsList);

        return "customer/report";
    }

    @GetMapping("report/comparison/{id}")
    public String comparisonReport(@PathVariable int id, Model model) {
        UserVehicle userVehicle = userVehicleService.findById(id);
        Vehicle vehicle = userVehicle.getVehicle();
        List<TestMetricsDTO> testMetricsList = testReportService.generateTestMetricsForUserVehicle(id);
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("userVehicle", userVehicle);
        model.addAttribute("testMetrics", testMetricsList);
        return "customer/BikeTestComparison";
    }


}
