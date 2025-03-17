package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    public User findByName(String name){
        return userRepository.findByName(name);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }


    public void saveAll(List<User> userList) {
        userRepository.saveAll(userList);
    }


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

}
