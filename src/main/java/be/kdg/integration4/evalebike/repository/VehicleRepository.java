package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.BikeSize;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

//    @Query("SELECT v FROM Vehicle v " +
//            "JOIN v.userVehicles uv " +
//            "LEFT JOIN v.testBench tb " +
//            "WHERE (:vehId IS NULL OR v.id = :vehId) " +
//            "AND (:vehBrand IS NULL OR LOWER(v.brand) LIKE LOWER(CAST(CONCAT('%', :vehBrand, '%') AS string))) " +
//            "AND (:vehModel IS NULL OR LOWER(v.model) LIKE LOWER(CAST(CONCAT('%', :vehModel, '%') AS string))) " +
//          //  "AND (:chassisNum IS NULL OR LOWER(v.chassisNumber) LIKE LOWER(CAST(CONCAT('%', :chassisNum, '%') AS string))) " +
//            "AND (:vehType IS NULL OR v.vehicleType = :vehType) " +
//            "AND (:motorType IS NULL OR LOWER(v.motorType) LIKE LOWER(CAST(CONCAT('%', :motorType, '%') AS string)))" +
//        //    "AND (:mileage IS NULL OR v.mileage = :mileage) " +
//            "AND (:ownerId IS NULL OR uv.user.id = :ownerId)" +
//            "AND (:testBenchId IS NULL OR tb.id = :testBenchId)" +
//            "AND (:productionYear IS NULL OR v.productionYear = :productionYear)" +
//            "AND (:bikeSize IS NULL OR v.bikeSize = :bikeSize)" +
//            "AND (:batteryCapacity IS NULL OR v.batteryCapacity = :batteryCapacity)" +
//            "AND (:maxSupport IS NULL OR v.maxSupport = :maxSupport)" +
//            "AND (:enginePowerMax IS NULL OR v.enginePowerMax = :enginePowerMax)" +
//            "AND (:enginePowerNominal IS NULL OR v.enginePowerNominal = :enginePowerNominal)" +
//            "AND (:engineTorque IS NULL OR v.engineTorque = :engineTorque)" +
//            "AND (:gearType IS NULL OR LOWER(v.gearType) LIKE LOWER(CAST(CONCAT('%', :gearType, '%') AS string)))")
//    List<Vehicle> findVehiclesByFilters(
//            Integer vehId, /*Integer mileage,*/ String vehBrand,
//            String vehModel,/* String chassisNum,*/ VehicleType vehType, String motorType,
//            Integer testBenchId, Integer ownerId,
//            Integer productionYear, BikeSize bikeSize, Integer batteryCapacity, Integer maxSupport,
//            Integer enginePowerMax, Integer enginePowerNominal, Integer engineTorque,
//            String gearType);

    Vehicle findById(int id);

    boolean existsById(int id);
    void deleteById(int id);
   // Vehicle findByChassisNumber(String chassisNumber);

}
