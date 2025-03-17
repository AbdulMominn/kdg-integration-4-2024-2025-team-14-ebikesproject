package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle findById(int id) {
        return vehicleRepository.findById(id).orElse(null);
    }

    public Vehicle createVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void saveAll(List<Vehicle> vehicles) {
        vehicleRepository.saveAll(vehicles);
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public void deleteById(int id) {
        vehicleRepository.deleteById(id);
    }

}
