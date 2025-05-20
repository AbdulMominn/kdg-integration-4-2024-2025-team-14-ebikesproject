package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import be.kdg.integration4.evalebike.repository.UserVehicleRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserVehicleService {

    private static final Logger logger = LoggerFactory.getLogger(UserVehicleService.class);

    private final UserVehicleRepository userVehicleRepository;
    private final VehicleRepository vehicleRepository;

    public UserVehicleService(UserVehicleRepository userVehicleRepository, VehicleRepository vehicleRepository) {
        this.userVehicleRepository = userVehicleRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public UserVehicle findById(int id){
        UserVehicle userVehicle = userVehicleRepository.findById(id);

        userVehicle.getVehicle().getUserVehicles().size();
        userVehicle.getUser().getUserVehicles().size();

        return userVehicle;
    }

    @Transactional
    public void createUserVehicle(UserVehicle userVehicle){
        userVehicleRepository.save(userVehicle);
    }

    @Transactional
    public void save(UserVehicle userVehicle){
        userVehicleRepository.save(userVehicle);
    }

    @Transactional
    public List<UserVehicle> findAllUserVehicles(){
        List<UserVehicle> userVehicles = userVehicleRepository.findAll();

        userVehicles.forEach( uv -> {
            uv.getUser();
            uv.getVehicle();
        });

        return userVehicles;
    }

    @Transactional
    public void delete(int id){
        if (userVehicleRepository.existsById(id)) {
            userVehicleRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id " + id);
        }
    }

//    @Transactional
//    public List<UserVehicle> findUserVehiclesByEverything(Integer vehId,
//                                                          Integer mileage, String vehBrand, String vehModel,
//                                                          String chassisNum, VehicleType vehType,
//                                                          String motorType, Integer testBenchId, Integer ownerId){
//
//        List<UserVehicle> userVehicles = userVehicleRepository.findUserVehiclesByEverything(
//                vehId, mileage, vehBrand, vehModel, chassisNum, vehType, motorType, testBenchId, ownerId);
//
//        userVehicles.forEach( uv -> {
//            uv.getUser().getUserVehicles().size();
//            uv.getVehicle().getUserVehicles().size();
//        });
//
//        logger.error("Vehicles fetched: " + userVehicles.size());
//
//        return userVehicles;
//    }

    @Transactional
    public List<UserVehicle> getBikesByUserId(int userId) {
        logger.debug("Fetching bikes for user with ID: " + userId);

        List<UserVehicle> userVehicles = userVehicleRepository.findByUser_id(userId);
        userVehicles.forEach(uv -> {
            uv.getUser();
            uv.getVehicle();
        });

        logger.debug("Fetched " + userVehicles.size() + " bikes for user ID: " + userId);
        return userVehicles;
    }

    @Transactional
    public List<UserVehicle> getVehiclesByUserId(int userId) {
        logger.debug("Fetching vehicles for user with ID: " + userId);
        List<UserVehicle> userVehicles= userVehicleRepository.findVehiclesByUserId(userId);
        logger.debug("Fetched " + userVehicles.size() + " vehicles for user ID: " + userId);
        return userVehicles;
    }

    public List<UserVehicle> getUserVehiclesByUserId(int userId) {
        return userVehicleRepository.findUserVehiclesByUserId(userId);
    }
    @Transactional
    public UserVehicle findByVehicleId(int vehicleId) {
        logger.debug("Fetching UserVehicle by vehicle ID: {}", vehicleId);
        return userVehicleRepository.findByVehicleId(vehicleId);
    }

    @Transactional
    public UserVehicle findByChassisNumber(String chassisNumber) {
        return userVehicleRepository.findUserVehicleByChassisNumber(chassisNumber);
    }



}
