package be.kdg.integration4.evalebike.presentation.controller.mvc;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/public")
public class PublicBikeController {

    private final VehicleService vehicleService;

    public PublicBikeController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/bikes")
    public String showBikes(Model model) {
        List<Vehicle> vehicles = vehicleService.findAllVehicles(); // Fetch all vehicles
        model.addAttribute("vehicles", vehicles); // Add vehicles to the model
        return "public/bikes"; // Return the correct view (public/bikes.html)
    }

    @GetMapping("/{id}")
    public String showBikeDetails(@PathVariable int id, Model model) {
        Vehicle vehicle = vehicleService.findById(id);
        model.addAttribute("bike", vehicle);
        return "public/bikeDetails"; // create later
    }
}
