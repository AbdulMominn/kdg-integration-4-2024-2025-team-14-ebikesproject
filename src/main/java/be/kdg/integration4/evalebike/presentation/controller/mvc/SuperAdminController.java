package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/superAdmin")
@PreAuthorize("hasRole('SUPERADMIN')")
public class SuperAdminController {
    private static final Logger logger = LoggerFactory.getLogger(SuperAdminController.class);

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    public SuperAdminController(UserService userService, BCryptPasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/dashboard")
    public String showSuperAdminDashboard(@RequestParam(required = false) String userId,
                                          @RequestParam(required = false) String userName,
                                          @RequestParam(required = false) String email,
                                          @RequestParam(required = false) String phone,
                                          @RequestParam(required = false) String address,
                                          @RequestParam(required = false) String role,
                                          @RequestParam(required = false) String vehId,
                                          @RequestParam(required = false) String vehModel,
                                          @RequestParam(required = false) String brand,
                                          @RequestParam(required = false) String vehicleType,
                                          @RequestParam(required = false) String bikeUserId,
                                          Model model){

        List <User> users = userService.findUserByEverything(userId == null || userId.isEmpty() ? null : Integer.parseInt(userId), userName, email, phone, address, role == null || role.isEmpty() ? null : Roles.valueOf(role));
        List<UserVehicle> vehicles = new ArrayList<>();

        User user1 = new User();
        user1.setId(1);
        user1.setName("Alice");
        user1.setEmail("alice@example.com");
        user1.setPhoneNumber("123-456-7890");
        user1.setAddress("123 Main St, Springfield");
        user1.setPassword("password123");
        user1.setRole(Roles.ADMINISTRATOR);

        User user2 = new User();
        user2.setId(2);
        user2.setName("Bob");
        user2.setEmail("bob@example.com");
        user2.setPhoneNumber("987-654-3210");
        user2.setAddress("456 Elm St, Metropolis");
        user2.setPassword("securePass!");
        user2.setRole(Roles.CUSTOMER);

        Vehicle vehicle1 = new Vehicle();
        vehicle1.setBrand("Brand A");
        vehicle1.setModel("Model X");
        vehicle1.setChassisNumber("CH123456");
        vehicle1.setVehicleType(VehicleType.EBIKE);
        vehicle1.setMotorType("Electric");

        Vehicle vehicle2 = new Vehicle();
        vehicle2.setBrand("Brand B");
        vehicle2.setModel("Model Y");
        vehicle2.setChassisNumber("CH654321");
        vehicle2.setVehicleType(VehicleType.SCOOTER);
        vehicle2.setMotorType("Gas");

        UserVehicle userVehicle1 = new UserVehicle(1, user1, vehicle1, null, 0);
        UserVehicle userVehicle2 = new UserVehicle(2, user2, vehicle2, null, 0);

        vehicles.add(userVehicle1);
        vehicles.add(userVehicle2);

// Bike filters
        if (vehId != null && !vehId.isEmpty()) {
            vehicles = vehicles.stream().filter(v -> v.getId() == Integer.parseInt(vehId)).collect(Collectors.toList());
        }

        if (vehModel != null && !vehModel.isEmpty()) {
            vehicles = vehicles.stream()
                    .filter(v -> v.getVehicle().getModel().toLowerCase().contains(vehModel.toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (brand != null && !brand.isEmpty()) {
            vehicles = vehicles.stream()
                    .filter(v -> v.getVehicle().getBrand().toLowerCase().contains(brand.toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (vehicleType != null && !vehicleType.isEmpty()) {
            vehicles = vehicles.stream()
                    .filter(v -> v.getVehicle().getVehicleType().name().equalsIgnoreCase(vehicleType))
                    .collect(Collectors.toList());
        }

        if (bikeUserId != null && !bikeUserId.isEmpty()) {
            vehicles = vehicles.stream()
                    .filter(v -> v.getUser().getId() == Integer.parseInt(bikeUserId))
                    .collect(Collectors.toList());
        }


        model.addAttribute("users", users);
        model.addAttribute("vehicles", vehicles);
        return "superAdmin/dashboard";
    }

    @GetMapping("/users/{id}")
    public String showUser(@PathVariable int id, Model model){
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "superAdmin/userDetails";
    }

    @GetMapping("/vehicles/{id}")
    public String showVehicle(@PathVariable int id, Model model){
        User user1 = new User();
        user1.setId(1);
        user1.setName("Alice");
        user1.setEmail("alice@example.com");
        user1.setPhoneNumber("123-456-7890");
        user1.setAddress("123 Main St, Springfield");
        user1.setPassword("password123");
        user1.setRole(Roles.ADMINISTRATOR);

        Vehicle vehicle1 = new Vehicle();
        vehicle1.setBrand("Brand A");
        vehicle1.setModel("Model X");
        vehicle1.setChassisNumber("CH123456");
        vehicle1.setVehicleType(VehicleType.EBIKE);
        vehicle1.setMotorType("Electric");

        UserVehicle userVehicle1 = new UserVehicle(1, user1, vehicle1, null, 0);

        model.addAttribute("userVeh", userVehicle1);
        return "superAdmin/vehicleDetails";
    }

    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable int id,
                             @ModelAttribute("user") User user,
                             @RequestParam("newPassword") String newPassword) {
        User existingUser = userService.findById(user.getId());

        // Update fields
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhoneNumber(user.getPhoneNumber());
        existingUser.setAddress(user.getAddress());
        existingUser.setRole(user.getRole());

        // Only update password if a new one is provided
        if (!newPassword.isEmpty()) {
            String encodedPassword = passwordEncoder.encode(newPassword);
            existingUser.setPassword(encodedPassword);
        }

        userService.save(existingUser);
        return "redirect:/superAdmin/users/" + user.getId();
    }

    @GetMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return "redirect:/superAdmin/dashboard";
    }
}
