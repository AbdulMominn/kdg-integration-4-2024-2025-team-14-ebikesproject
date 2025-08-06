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

    public PublicBikeController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String showBikes(Model model) {
        List<Vehicle> vehicles = vehicleService.findAllVehicles();
        model.addAttribute("vehicles", vehicles); 
        return "public/bikes";
    }

}
