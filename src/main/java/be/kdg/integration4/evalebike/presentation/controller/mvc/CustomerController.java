package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.TestReport;
import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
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

    public CustomerController(UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, UserRepository userRepository, TestReportService testReportService) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.userRepository = userRepository;
        this.testReportService = testReportService;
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
        UserVehicle userVehicle = userVehicleService.findByVehicleId(id);
        model.addAttribute("vehicle", userVehicle.getVehicle());
        model.addAttribute("userVehicle", userVehicle);
        double maxEnginePower = testReportService.getMaxEnginePower(id);
        model.addAttribute("maxEnginePower", maxEnginePower);
        double originalEnginePower = userVehicle.getVehicle().getEnginePowerMax();
        double deviationPower = ((originalEnginePower - maxEnginePower) / originalEnginePower) * 100;
        double deviationRounded = Math.round(deviationPower * 100.0) / 100.0;
        model.addAttribute("enginePowerDeviation", deviationRounded);
        double maxEngineTorque= testReportService.getMaxEngineTorque(id);
        model.addAttribute("maxEngineTorque", maxEngineTorque);
        double orignalEngineTorque = userVehicle.getVehicle().getEngineTorque();
        double deviationTorque=((orignalEngineTorque-maxEngineTorque)/orignalEngineTorque) * 100;
        double roundedTorque = Math.round(deviationTorque* 100.0) / 100.0;
        model.addAttribute("engineTorqueDeviation", roundedTorque);




        return "customer/report";
    }


}
