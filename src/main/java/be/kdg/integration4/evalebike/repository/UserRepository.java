package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByName(String name);

    User findByEmail(String email);
}
