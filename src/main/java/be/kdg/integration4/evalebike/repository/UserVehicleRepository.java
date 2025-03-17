package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.UserVehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserVehicleRepository extends JpaRepository<UserVehicle, Long> {
}
