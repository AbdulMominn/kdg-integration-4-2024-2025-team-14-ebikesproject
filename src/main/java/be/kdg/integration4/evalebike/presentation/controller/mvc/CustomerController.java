package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.service.UserService;
import be.kdg.integration4.evalebike.service.UserVehicleService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final UserService userService;
    private final VehicleService vehicleService;
    private final UserVehicleService userVehicleService;
    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
    private final UserRepository userRepository;

    public CustomerController(UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, UserRepository userRepository) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.userRepository = userRepository;
    }

    @GetMapping("customerDashboard")
    public String customerDashboard(@AuthenticationPrincipal CustomUserDetails customUserDetails, Model model) {
        int id = customUserDetails.getId();
        System.out.println(id);
        List<Vehicle> vehicles = userVehicleService.getVehiclesByUserId(id);
        System.out.println(vehicles);
        model.addAttribute("userDetails", customUserDetails);
        model.addAttribute("vehicles", vehicles);
        return "customer/customerDashboard";
    }

//    @GetMapping("reportOverview")
//    public String reportOverview(Model model) {
//        return "customer/reportOverview";
//    }
@GetMapping("reportOverview")
public String reportOverview(@AuthenticationPrincipal CustomUserDetails customUserDetails, Model model) {
         int id = customUserDetails.getId();
         System.out.println(id);
         List<Vehicle> vehicles = userVehicleService.getVehiclesByUserId(id);
        System.out.println(vehicles);
         model.addAttribute("vehicles", vehicles);

         return "customer/reportOverview";

}

    @GetMapping("reportDetail")
    public String reportDetail(Model model) {
        return "customer/reportDetail";
    }


}
