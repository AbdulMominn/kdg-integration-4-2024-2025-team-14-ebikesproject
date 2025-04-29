package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.BikeSize;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.BikeDTO;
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

//    @Transactional
//    public List<Vehicle> findVehiclesByEverything(Integer vehId,
//                                          /* Integer mileage,*/ String vehBrand, String vehModel,
//                                          /* String chassisNum,*/ VehicleType vehType,
//                                           String motorType, Integer testBenchId, Integer ownerId,
//                                           Integer productionYear, BikeSize bikeSize, Integer batteryCapacity, Integer maxSupport,
//                                           Integer enginePowerMax, Integer enginePowerNominal, Integer engineTorque,
//                                           String gearType) {
//
//        List<Vehicle> vehicles = vehicleRepository.findVehiclesByFilters(
//                vehId,/* mileage,*/ vehBrand, vehModel, /* chassisNum,*/
//                vehType, motorType, testBenchId, ownerId,
//                productionYear, bikeSize, batteryCapacity, maxSupport,
//                enginePowerMax, enginePowerNominal, engineTorque,
//                gearType);
//
//        vehicles.forEach(v ->{
//            v.getUserVehicles().size();
//            v.getUserVehicles().forEach(uv ->{
//                uv.getUser().getName();
//            });});
//
//        return vehicles;
//    }

    @Transactional
    public BikeDTO getVehicleById(int id) {
        Vehicle vehicle = vehicleRepository.findById(id);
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
