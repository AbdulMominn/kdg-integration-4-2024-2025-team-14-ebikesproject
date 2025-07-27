package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.repository.PasswordSetupTokenRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final LogService logService;
    private final PasswordSetupTokenRepository passwordSetupTokenRepository;

    public UserService(UserRepository userRepository, LogService logService, PasswordSetupTokenRepository passwordSetupTokenRepository) {
        this.userRepository = userRepository;
        this.logService = logService;
        this.passwordSetupTokenRepository = passwordSetupTokenRepository;
    }

    @Transactional
    public User findById(int id) {
        User user = userRepository.findById(id)
                .orElse(null);

        assert user != null;
        user.getUserVehicles()
                .forEach( v -> {
                    v.getVehicle().getModel();
                });
        user.getTestBenches().size();

        return user;
    }

    public User findByName(String name){
        return userRepository.findByName(name);
    }

    public void createUser(User user) {
        System.out.println(user+"creating user");

        logService.save(new Log("UserService.class",
                "Created a new User: " + user.getName(), LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                getCurrentUser() != null ? getCurrentUser().getEmail() : null));

        userRepository.save(user);
    }

    public void save(User user){
        logService.save(new Log("UserService.class",
                "Saved a User: " + user.getName(), LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                getCurrentUser() != null ? getCurrentUser().getEmail() : null));

        userRepository.save(user);
    }


    public void saveAll(List<User> userList) {
        userRepository.saveAll(userList);
    }


    @Transactional
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        users.forEach(u -> {
            u.getUserVehicles()
                    .forEach( v -> {
                        v.getVehicle().getModel();
                    });
            u.getTestBenches().size();
        });
        return users;
    }

    @Transactional
    public void deleteUser(int id) {
        if (userRepository.existsById(id)) {
            User user = findById(id);
            user.getTestBenches().clear();
            save(user);

            PasswordSetupToken pass = passwordSetupTokenRepository.findByUserId(id);
            pass.setUser(null);
            passwordSetupTokenRepository.save(pass);
            passwordSetupTokenRepository.delete(pass);

            logService.save(new Log("UserService.class",
                    "Deleted the user: " + findById(id).getName() + " along with its associated UserVehicles, tests, and password setup tokens",
                    LocalDateTime.now(),
                    LogSeverity.INFO, LogType.INFO,
                    getCurrentUser() != null ? getCurrentUser().getEmail() : null));

            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id " + id);
        }
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public List<User> findUsersByNameContaining(String name){
        List<User> users = userRepository.findUsersByNameContaining(name);
        users.forEach( u -> {
            u.getUserVehicles()
                    .forEach( v -> {
                        v.getVehicle().getModel();
                    });
            u.getTestBenches().size();
        });
        return users;
    }

    @Transactional
    public List<User> findUsersByRole(Roles role){
        List<User> users = userRepository.findUsersByRole(role);
        users.forEach( u -> {
            u.getUserVehicles()
                    .forEach( v -> {
                        v.getVehicle().getModel();
                    });
            u.getTestBenches().size();
        });
        return users;
    }

    @Transactional
    public List<User> findUserByEverything(Integer id, String name, String email, String phoneNumber, String address, List<Roles> roles){
        roles = roles.isEmpty() ? null : roles;
        List<User> users = userRepository.findUsersByIdAndNameAndEmailAndPhoneNumberAndAddressAndRole(id, name, email, phoneNumber, address, roles);
        users.forEach( u -> {
            u.getUserVehicles()
                    .forEach( v -> {
                        v.getVehicle().getModel();
                    });
            u.getTestBenches().size();
        });
        return users;
    }

    @Transactional
    public List<User> findUserByEverything(Integer id, String name, String email, String phoneNumber, String address, Roles role){
        List<Roles> roles = new ArrayList<>();
        roles.add(role);
        return findUserByEverything(id, name, email, phoneNumber, address, roles);
    }

    @Transactional
    public List<User> getAllCustomers() {
        return userRepository.findUsersByRole(Roles.CUSTOMER);
    }


    @Transactional
    public List<User> getAllByRole(Roles role){
        return userRepository.findUsersByRole(role);
    }


    @Transactional
    public List<User> getRolesWithTestBenches(Roles role){
        return userRepository.findUserWithTestBench(role);
    }


    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
            Object principal = auth.getPrincipal();
            if (principal instanceof UserDetails) {
                return findByName(((CustomUserDetails) principal).getName());
            }
        }
        return null;
    }

}
