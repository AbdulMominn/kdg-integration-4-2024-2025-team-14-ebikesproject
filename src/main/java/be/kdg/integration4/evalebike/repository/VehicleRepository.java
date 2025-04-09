package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.domain.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    @Query("SELECT v FROM Vehicle v " +
            "JOIN v.userVehicles uv " +
            "LEFT JOIN v.testBench tb " +
            "WHERE (:vehId IS NULL OR v.id = :vehId) " +
            "AND (:vehBrand IS NULL OR LOWER(v.brand) LIKE LOWER(CAST(CONCAT('%', :vehBrand, '%') AS string))) " +
            "AND (:vehModel IS NULL OR LOWER(v.model) LIKE LOWER(CAST(CONCAT('%', :vehModel, '%') AS string))) " +
            "AND (:chassisNum IS NULL OR LOWER(v.chassisNumber) LIKE LOWER(CAST(CONCAT('%', :chassisNum, '%') AS string))) " +
            "AND (:vehType IS NULL OR v.vehicleType = :vehType) " +
            "AND (:motorType IS NULL OR LOWER(v.motorType) LIKE LOWER(CAST(CONCAT('%', :motorType, '%') AS string)))" +
            "AND (CAST(:purchaseDate as DATE) IS NULL OR uv.purchaseDate = :purchaseDate) " +
            "AND (:mileage IS NULL OR uv.mileage = :mileage) " +
            "AND (:ownerId IS NULL OR uv.user.id = :ownerId)" +
            "AND (:testBenchId IS NULL OR tb.id = :testBenchId)")
    List<Vehicle> findVehiclesByFilters(
            Integer vehId, LocalDate purchaseDate, Integer mileage, String vehBrand,
            String vehModel, String chassisNum, VehicleType vehType, String motorType,
            Integer testBenchId, Integer ownerId);

    Vehicle findById(int id);

    boolean existsById(int id);

    void deleteById(int id);
    Vehicle findByChassisNumber(String chassisNumber);

}
