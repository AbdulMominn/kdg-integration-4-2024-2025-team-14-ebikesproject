package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import be.kdg.integration4.evalebike.repository.UserVehicleRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserVehicleService {

    private static final Logger logger = LoggerFactory.getLogger(UserVehicleService.class);

    private final UserVehicleRepository userVehicleRepository;

    public UserVehicleService(UserVehicleRepository userVehicleRepository) {
        this.userVehicleRepository = userVehicleRepository;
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

    @Transactional
    public List<UserVehicle> findUserVehiclesByEverything(Integer vehId, LocalDate purchaseDate,
                                                          Integer mileage, String vehBrand, String vehModel,
                                                          String chassisNum, VehicleType vehType,
                                                          String motorType, Integer testBenchId, Integer ownerId){

        List<UserVehicle> userVehicles = userVehicleRepository.findUserVehiclesByIdAndPurchaseDateAndMileageAndVehicle_BrandAndVehicle_ModelAndVehicle_ChassisNumberAndVehicle_VehicleTypeAndVehicle_MotorTypeAndVehicle_TestBenchAndVehicle_UserVehicles(
                vehId, purchaseDate, mileage, vehBrand, vehModel, chassisNum, vehType, motorType, testBenchId, ownerId);

        userVehicles.forEach( uv -> {
            uv.getUser().getUserVehicles().size();
            uv.getVehicle().getUserVehicles().size();
        });

        logger.error("Vehicles fetched: " + userVehicles.size());

        return userVehicles;
    }
}
