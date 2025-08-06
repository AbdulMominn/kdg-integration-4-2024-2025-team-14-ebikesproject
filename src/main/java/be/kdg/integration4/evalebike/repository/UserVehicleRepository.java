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

    UserVehicle findById(int id);

    List<UserVehicle> findByUser_id(int userId);
    boolean existsById(int id);

    void deleteById(int id);

    @Query("SELECT uv  FROM UserVehicle uv  JOIN FETCH  uv.vehicle v WHERE uv.user.id = :userId")
    List<UserVehicle> findVehiclesByUserId(@Param("userId") int userId);

    List<UserVehicle> findUserVehiclesByUserId(int userId);

    @Query("SELECT uv FROM UserVehicle uv WHERE uv.chassisNumber = :chassisNumber")
    UserVehicle findUserVehicleByChassisNumber(@Param("chassisNumber") String chassisNumber);
}
