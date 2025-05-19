package be.kdg.integration4.evalebike.presentation.controller.mvc;
import be.kdg.integration4.evalebike.domain.TestReport;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.service.TestReportService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/public/bikes")
public class PublicBikeController {

    private final VehicleService vehicleService;
    private final TestReportService testReportService;

    public PublicBikeController(VehicleService vehicleService, TestReportService testReportService) {
        this.vehicleService = vehicleService;
        this.testReportService = testReportService;
    }

    @GetMapping
    public String showBikes(Model model) {
        List<Vehicle> vehicles = vehicleService.findAllVehicles(); // Fetch all vehicles
        model.addAttribute("vehicles", vehicles); // Add vehicles to the model
        return "public/bikes"; // Return the correct view (public/bikes.html)
    }

}
