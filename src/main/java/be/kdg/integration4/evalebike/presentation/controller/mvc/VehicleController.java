package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.presentation.controller.api.dto.BikeDTO;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/bikes")
public class VehicleController {

    private static final Logger logger = LoggerFactory.getLogger(VehicleController.class);
    private VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{userVehicleId}")
    public ResponseEntity<BikeDTO> getBikeByUserVehicleId(@PathVariable int userVehicleId) {
        logger.debug("Getting bike details for userVehicleId={}", userVehicleId);
        BikeDTO bikeDTO = vehicleService.getVehicleByUserVehicleId(userVehicleId);
        return ResponseEntity.ok(bikeDTO);
    }


}
