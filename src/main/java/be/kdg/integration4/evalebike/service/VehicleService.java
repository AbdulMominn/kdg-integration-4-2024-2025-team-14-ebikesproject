package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.BikeDTO;
import be.kdg.integration4.evalebike.repository.UserVehicleRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private static final Logger logger = LoggerFactory.getLogger(VehicleService.class);

    private final VehicleRepository vehicleRepository;
    private final UserVehicleRepository userVehicleRepository;
    private final LogService logService;
    private final UserService userService;

    public VehicleService(VehicleRepository vehicleRepository, UserVehicleRepository userVehicleRepository, LogService logService, UserService userService) {
        this.vehicleRepository = vehicleRepository;
        this.userVehicleRepository = userVehicleRepository;
        this.logService = logService;
        this.userService = userService;
    }

    @Transactional
    public Vehicle findById(int id) {
        Vehicle vehicle = vehicleRepository.findById(id);

        vehicle.getUserVehicles().size();
        vehicle.getUserVehicles().forEach(uv ->{
            uv.getUser().getName();});

        return vehicle;
    }

    @Transactional
    public void createVehicle(Vehicle vehicle) {
        vehicleRepository.save(vehicle);
    }

    @Transactional
    public void save(Vehicle vehicle) {
        logService.save(new Log("VehicleService.class",
                "Saved the Vehicle with id " + vehicle.getId() + " and model " + vehicle.getModel(),
                LocalDateTime.now(), LogSeverity.INFO, LogType.INFO,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));


        vehicleRepository.save(vehicle);
    }

    @Transactional
    public List<Vehicle> findAllVehicles() {
        List<Vehicle> vehicles = vehicleRepository.findAll();

        vehicles.forEach(v ->{
            v.getUserVehicles().size();
            v.getUserVehicles().forEach(uv ->{
                uv.getUser().getName();
            });});

        return vehicles;
    }

    @Transactional
    public void delete(int id) {
        if (vehicleRepository.existsById(id)) {
            vehicleRepository.deleteById(id);

            logService.save(new Log("VehicleService.class",
                    "Saved the Vehicle with id " + id + " and model " + findById(id).getModel(),
                    LocalDateTime.now(), LogSeverity.INFO, LogType.INFO,
                    userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));

        } else {
            throw new RuntimeException("Vehicle not found with id " + id);
        }
    }

    @Transactional
    public List<Vehicle> findVehiclesByEverything(Integer vehId,
                                           String vehBrand, String vehModel, VehicleType vehType,
                                           String motorType, Integer ownerId,
                                           Integer productionYear, BikeSize bikeSize, Integer batteryCapacity,
                                           Integer maxSupport,
                                           Integer enginePowerMax, Integer enginePowerNominal, Integer engineTorque,
                                           String gearType) {

        List<Vehicle> vehicles = vehicleRepository.findVehiclesByFilters(
                vehId, vehBrand, vehModel,
                vehType, motorType, ownerId,
                productionYear, bikeSize, batteryCapacity, maxSupport,
                enginePowerMax, enginePowerNominal, engineTorque,
                gearType);

        vehicles.forEach(v ->{
            v.getUserVehicles().size();
            v.getUserVehicles().forEach(uv ->{
                uv.getUser().getName();
            });});

        if (vehicles.isEmpty()){
            logger.error("No vehicles found");
        }

        return vehicles;
    }

//    @Transactional
//    public BikeDTO getVehicleById(int id) {
//        Vehicle vehicle = vehicleRepository.findById(id);
//        BikeDTO bikeDTO = new BikeDTO();
//        bikeDTO.setId(vehicle.getId());
//        bikeDTO.setBrand(vehicle.getBrand());
//        bikeDTO.setBatteryCapacity(vehicle.getBatteryCapacity());
//        bikeDTO.setMaxSupport(vehicle.getMaxSupport());
//        bikeDTO.setEnginePowerMax(vehicle.getEnginePowerMax());
//        bikeDTO.setEnginePowerNominal(vehicle.getEnginePowerNominal());
//        bikeDTO.setEngineTorque(vehicle.getEngineTorque());
//        return bikeDTO;
//    }

    @Transactional
    public BikeDTO getVehicleByUserVehicleId(int userVehicleId) {
        // Find UserVehicle by ID
        UserVehicle userVehicle = userVehicleRepository.findById(userVehicleId);
        if (userVehicle == null) {
            throw new EntityNotFoundException("UserVehicle with ID " + userVehicleId + " not found.");
        }

        // Get the Vehicle object from UserVehicle
        Vehicle vehicle = userVehicle.getVehicle();

        if (vehicle == null) {
            throw new EntityNotFoundException("Vehicle associated with UserVehicle ID " + userVehicleId + " not found.");
        }

        // Convert the Vehicle entity to a DTO (BikeDTO in this case)
        BikeDTO bikeDTO = new BikeDTO();
        bikeDTO.setId(vehicle.getId());
        bikeDTO.setBrand(vehicle.getBrand());
        bikeDTO.setBatteryCapacity(vehicle.getBatteryCapacity());
        bikeDTO.setMaxSupport(vehicle.getMaxSupport());
        bikeDTO.setEnginePowerMax(vehicle.getEnginePowerMax());
        bikeDTO.setEnginePowerNominal(vehicle.getEnginePowerNominal());
        bikeDTO.setEngineTorque(vehicle.getEngineTorque());

        return bikeDTO;
    }





}
