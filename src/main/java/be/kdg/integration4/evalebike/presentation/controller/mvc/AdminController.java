package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/superAdmin")
public class AdminController {
    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showSuperAdminDashboard(Model model){
        List<User> users = userService.getAllUsers();

        /*
        new ArrayList<>();
        User user1 = new User();
        user1.setName("Alice");
        user1.setEmail("alice@example.com");
        user1.setPhoneNumber("123-456-7890");
        user1.setAddress("123 Main St, Springfield");
        user1.setPassword("password123");
        user1.setRole(Roles.ADMINISTRATOR);

        User user2 = new User();
        user2.setName("Bob");
        user2.setEmail("bob@example.com");
        user2.setPhoneNumber("987-654-3210");
        user2.setAddress("456 Elm St, Metropolis");
        user2.setPassword("securePass!");
        user2.setRole(Roles.CUSTOMER);

        users.add(user1);
        users.add(user2);
        model.addAttribute("users", users);
         */

        return "superAdmin/dashboard";
    }
}











