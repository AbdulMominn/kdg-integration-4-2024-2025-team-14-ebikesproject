package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface UserRepository extends JpaRepository<User, Integer> {


    User findByName(String name);
    User findByEmail(String email);

    @Query("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> findUsersByNameContaining(String name);

    List<User> findUsersByRole(Roles role);

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.testBenches tb WHERE u.role = :role")
    List<User> findUserWithTestBench(Roles role);

    User findByEmailContainingIgnoreCase(String email);

    @Query("SELECT u FROM User u WHERE " +
            "(:id IS NULL OR u.id = :id) AND " +
            "(:name IS NULL OR LOWER(u.name) LIKE LOWER(CAST(CONCAT('%', :name, '%') AS string))) AND " +
            "(:email IS NULL OR LOWER(u.email) LIKE LOWER(CAST(CONCAT('%', :email, '%') AS string))) AND " +
            "(:phoneNumber IS NULL OR LOWER(u.phoneNumber) LIKE LOWER(CAST(CONCAT('%', :phoneNumber, '%') AS string))) AND " +
            "(:address IS NULL OR LOWER(u.address) LIKE LOWER(CAST(CONCAT('%', :address, '%') AS string))) AND " +
            "(:roles IS NULL OR u.role IN :roles)")
    List<User> findUsersByIdAndNameAndEmailAndPhoneNumberAndAddressAndRole(Integer id, String name, String email, String phoneNumber, String address, List<Roles> roles);
}
