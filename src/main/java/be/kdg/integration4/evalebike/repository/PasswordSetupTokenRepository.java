package be.kdg.integration4.evalebike.repository;

import be.kdg.integration4.evalebike.domain.PasswordSetupToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasswordSetupTokenRepository extends JpaRepository<PasswordSetupToken, Long> {
    PasswordSetupToken findByToken(String token);

    PasswordSetupToken findByUserId(int id);
}
