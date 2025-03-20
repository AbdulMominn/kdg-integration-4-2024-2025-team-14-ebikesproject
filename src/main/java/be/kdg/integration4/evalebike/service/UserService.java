package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User findById(int id) {
        User user = userRepository.findById(id)
                .orElse(null);

        assert user != null;
        user.getUserVehicles().size();
        user.getTestBench();

        return user;
    }

    public User findByName(String name){
        return userRepository.findByName(name);
    }

    public void createUser(User user) {
        System.out.println(user+"creating user");
        userRepository.save(user);
    }

    public void save(User user){
        userRepository.save(user);
    }


    public void saveAll(List<User> userList) {
        userRepository.saveAll(userList);
    }


    @Transactional
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        users.forEach(u -> {
            u.getUserVehicles().size();
            u.getTestBench();
        });
        return users;
    }

    @Transactional
    public void deleteUser(int id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id " + id);
        }
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public User updateUser(@RequestBody User user) {
        return userRepository.findById(user.getId())
                .map(u -> {
                    u.setName(user.getName());
                    u.setEmail(user.getEmail());
                    u.setPhoneNumber(user.getPhoneNumber());
                    u.setAddress(user.getAddress());
                    u.setPassword(user.getPassword());
                    u.setRole(user.getRole());
                    u.setTestBench(user.getTestBench());
                    u.setUserVehicles(user.getUserVehicles());
                    return userRepository.save(u);
                })
                .orElseThrow(() -> new EntityNotFoundException("User not found!"));
    }

    @Transactional
    public List<User> findUsersByNameContaining(String name){
        List<User> users = userRepository.findUsersByNameContaining(name);
        users.forEach( u -> {
            u.getUserVehicles().size();
            u.getTestBench();
        });
        return users;
    }

    @Transactional
    public List<User> findUsersByRole(Roles role){
        List<User> users = userRepository.findUsersByRole(role);
        users.forEach( u -> {
            u.getUserVehicles().size();
            u.getTestBench();
        });
        return users;
    }

    @Transactional
    public List<User> findUserByEverything(Integer id, String name, String email, String phoneNumber, String address, Roles role){
        List<User> users = userRepository.findUsersByIdAndNameAndEmailAndPhoneNumberAndAddressAndRole(id, name, email, phoneNumber, address, role);
        users.forEach( u -> {
            u.getUserVehicles().size();
            u.getTestBench();
        });
        return users;
    }
}
