package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private static final Logger logger = LoggerFactory.getLogger(VehicleService.class);

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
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
        } else {
            throw new RuntimeException("Vehicle not found with id " + id);
        }
    }

    @Transactional
    public List<Vehicle> findVehiclesByEverything(Integer vehId,
                                           Integer mileage, String vehBrand, String vehModel,
                                           String chassisNum, VehicleType vehType,
                                           String motorType, Integer testBenchId, Integer ownerId) {

        List<Vehicle> vehicles = vehicleRepository.findVehiclesByFilters(
                vehId, mileage, vehBrand, vehModel, chassisNum, vehType, motorType, testBenchId, ownerId);

        vehicles.forEach(v ->{
            v.getUserVehicles().size();
            v.getUserVehicles().forEach(uv ->{
                uv.getUser().getName();
            });});

        logger.error("Vehicles fetched: " + vehicles.size());

        return vehicles;
    }

//    @Transactional
//    public List<Vehicle> getBikesByCustomerId(int customerId) {
//        return vehicleRepository.findByUserId(customerId);
//    }
}


