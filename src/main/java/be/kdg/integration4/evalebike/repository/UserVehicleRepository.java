package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserVehicleRepository extends JpaRepository<UserVehicle, Long> {

//    @Query("SELECT uv FROM UserVehicle uv " +
//            "JOIN uv.vehicle v " +
//            "LEFT JOIN v.testBench tb " +
//            "WHERE (:vehId IS NULL OR uv.id = :vehId) " +
//          //  "AND (:mileage IS NULL OR v.mileage = :mileage) " +
//            "AND (:vehBrand IS NULL OR LOWER(v.brand) LIKE LOWER(CAST(CONCAT('%', :vehBrand, '%') AS string))) " +
//            "AND (:vehModel IS NULL OR LOWER(v.model) LIKE LOWER(CAST(CONCAT('%', :vehModel, '%') AS string))) " +
//         //   "AND (:chassisNum IS NULL OR LOWER(v.chassisNumber) LIKE LOWER(CAST(CONCAT('%', :chassisNum, '%') AS string))) " +
//            "AND (:vehType IS NULL OR v.vehicleType = :vehType) " +
//            "AND (:motorType IS NULL OR LOWER(v.motorType) LIKE LOWER(CAST(CONCAT('%', :motorType, '%') AS string))) " +
//            "AND (:testBenchId IS NULL OR tb.id = :testBenchId) " +
//            "AND (:ownerId IS NULL OR uv.user.id = :ownerId)")
//    List<UserVehicle> findUserVehiclesByEverything(
//            Integer vehId, Integer mileage, String vehBrand,
//            String vehModel, String chassisNum, VehicleType vehType, String motorType,
//            Integer testBenchId, Integer ownerId);

    UserVehicle findById(int id);

    List<UserVehicle> findByUser_id(int userId);
    boolean existsById(int id);

    void deleteById(int id);

    //Get bikes for the user by user id
    @Query("SELECT uv  FROM UserVehicle uv  JOIN FETCH  uv.vehicle v WHERE uv.user.id = :userId")
    List<UserVehicle> findVehiclesByUserId(@Param("userId") int userId);

    List<UserVehicle> findUserVehiclesByUserId(int userId);

    @Query("SELECT uv FROM UserVehicle uv JOIN FETCH uv.vehicle WHERE uv.vehicle.id = :vehicleId")
    UserVehicle findByVehicleId(@Param("vehicleId") int vehicleId);

    @Query("SELECT uv FROM UserVehicle uv WHERE uv.chassisNumber = :chassisNumber")
    UserVehicle findUserVehicleByChassisNumber(@Param("chassisNumber") String chassisNumber);
}
