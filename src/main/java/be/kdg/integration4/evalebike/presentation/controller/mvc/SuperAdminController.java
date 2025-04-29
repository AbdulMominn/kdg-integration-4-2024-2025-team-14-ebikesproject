package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.service.TestBenchService;
import be.kdg.integration4.evalebike.service.UserService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/superAdmin")
@PreAuthorize("hasRole('SUPERADMIN')")
public class SuperAdminController {
    private static final Logger logger = LoggerFactory.getLogger(SuperAdminController.class);
    private final UserService userService;
    private final VehicleService vehicleService;
    private final TestBenchService testBenchService;
    private final BCryptPasswordEncoder passwordEncoder;
    public SuperAdminController(UserService userService, VehicleService vehicleService, TestBenchService testBenchService,
                                BCryptPasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.vehicleService = vehicleService;
        this.testBenchService = testBenchService;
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
                                          @RequestParam(required = false) Integer mileage,
                                          @RequestParam(required = false) String chassisNumber,
                                          @RequestParam(required = false) String motorType,
                                          @RequestParam(required = false) String testBenchId,
                                          @RequestParam(required = false, defaultValue = "Users") String currentCategory,
                                          Model model) {
        List <User> users = userService.findUserByEverything(
                userId == null || userId.isEmpty() ? null : Integer.parseInt(userId),
                userName, email, phone, address,
                role == null || role.isEmpty() ? null : Roles.valueOf(role));

        model.addAttribute("users", users);
        model.addAttribute("currentCategory", currentCategory);
        return "superAdmin/dashboard";
    }

    @GetMapping("/employees")
    public String showEmployees(@RequestParam(required = false) String userId,
                                @RequestParam(required = false) String userName,
                                @RequestParam(required = false) String email,
                                @RequestParam(required = false) String phone,
                                @RequestParam(required = false) String address,
                                @RequestParam(required = false) String role,
                                Model model) {

        List<Roles> roles = List.of(Roles.ADMINISTRATOR, Roles.SUPERADMIN, Roles.TECHNICIAN);

        List <User> users = userService.findUserByEverything(
                userId == null || userId.isEmpty() ? null : Integer.parseInt(userId),
                userName, email, phone, address,
                role == null || role.isEmpty() ? roles : List.of(Roles.valueOf(role)));

        model.addAttribute("users", users);
        return "superAdmin/employees";
    }

    @GetMapping("/customers")
    public String showCustomers(@RequestParam(required = false) String userId,
                                @RequestParam(required = false) String userName,
                                @RequestParam(required = false) String email,
                                @RequestParam(required = false) String phone,
                                @RequestParam(required = false) String address,
                                @RequestParam(required = false) String role,
                                Model model){
        Roles roles = Roles.CUSTOMER;
        List <User> users = userService.findUserByEverything(
                userId == null || userId.isEmpty() ? null : Integer.parseInt(userId),
                userName, email, phone, address,
                role == null || role.isEmpty() ? roles : Roles.valueOf(role));
        model.addAttribute("users", users);
        return "superAdmin/customers";
    }

//    @GetMapping("/vehicles")
//    public String showVehicles(@RequestParam(required = false) String vehId,
//                               @RequestParam(required = false) Integer productionYear,
//                               @RequestParam(required = false) String vehModel,
//                               @RequestParam(required = false) String brand,
//                               @RequestParam(required = false) String vehicleType,
//                               @RequestParam(required = false) String bikeSize,
//                               @RequestParam(required = false) String bikeUserId,
//                               @RequestParam(required = false) Integer mileage,
//                               @RequestParam(required = false) String chassisNumber,
//                               @RequestParam(required = false) Integer batteryCapacity,
//                               @RequestParam(required = false) Integer maxSupport,
//                               @RequestParam(required = false) Integer enginePowerMax,
//                               @RequestParam(required = false) Integer enginePowerNominal,
//                               @RequestParam(required = false) Integer engineTorque,
//                               @RequestParam(required = false) String motorType,
//                               @RequestParam(required = false) String gearType,
//                               @RequestParam(required = false) String testBenchId,
//                               Model model){
//
//        List<Vehicle> vehicles = vehicleService.findVehiclesByEverything(
//                vehId == null || vehId.isEmpty() ? null : Integer.parseInt(vehId),
//              /* mileage,*/ brand, vehModel, /*chassisNumber,*/
//                vehicleType == null || vehicleType.isEmpty() ? null : VehicleType.valueOf(vehicleType),
//                motorType,
//                testBenchId == null || testBenchId.isEmpty() ? null : Integer.parseInt(testBenchId),
//                bikeUserId == null || bikeUserId.isEmpty() ? null : Integer.parseInt(bikeUserId),
//                productionYear,
//                bikeSize == null || bikeSize.isEmpty() ? null : BikeSize.valueOf(bikeSize),
//                batteryCapacity, maxSupport, enginePowerMax, enginePowerNominal, engineTorque,
//                gearType);
//
//        model.addAttribute("vehicles", vehicles);
//
//        return "superAdmin/vehicles";
//    }

//    @GetMapping("/testBenches")
//    public String showTestBenches(@RequestParam(required = false) String id,
//                                  @RequestParam(required = false) String location,
//                                  @RequestParam(required = false) String status,
//                                  @RequestParam(required = false) String vehicleId,
//                                  @RequestParam(required = false) String userId,
//                                  Model model){
//
//        List<TestBench> testBenches = testBenchService.findTestBenchByEverything(
//                id == null || id.isEmpty() ? null : Integer.parseInt(id),
//                location,
//                status == null || status.isEmpty() ? null : Status.valueOf(status),
//                vehicleId == null || vehicleId.isEmpty() ? null : Integer.parseInt(vehicleId),
//                userId == null || userId.isEmpty() ? null : Integer.parseInt(userId));
//
//        model.addAttribute("testBenches", testBenches);
//
//        return "superAdmin/testBenches";
//    }

    @GetMapping("/users/{id}")
    public String showUser(@PathVariable int id,
                           @RequestParam(required = false) String origin,
                           Model model){
        User user = userService.findById(id);
        model.addAttribute("user", user);
        model.addAttribute("origin", origin);
        return "superAdmin/userDetails";
    }

    @GetMapping("/vehicles/{id}")
    public String showVehicle(@PathVariable int id, Model model){

        Vehicle vehicle = vehicleService.findById(id);

        model.addAttribute("vehicle", vehicle);
        return "superAdmin/vehicleDetails";
    }

//    @GetMapping("/testBenches/{id}")
//    public String showTestBench(@PathVariable int id, Model model){
//        TestBench testBench = testBenchService.getTestBenchById(id);
//
//        model.addAttribute("testBench", testBench);
//        return "superAdmin/testBenchDetails";
//    }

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

    @PostMapping("/vehicles/{id}")
    public String updateVehicle(@PathVariable int id,
                             @ModelAttribute("vehicle") Vehicle vehicle) {
        Vehicle existingVehicle = vehicleService.findById(vehicle.getId());
        // Update fields
        existingVehicle.setBrand(vehicle.getBrand());
        existingVehicle.setModel(vehicle.getModel());
      //  existingVehicle.setChassisNumber(vehicle.getChassisNumber());
        existingVehicle.setProductionYear(vehicle.getProductionYear());
        existingVehicle.setVehicleType(vehicle.getVehicleType());
        existingVehicle.setMotorType(vehicle.getMotorType());
        existingVehicle.setBikeSize(vehicle.getBikeSize());
        //existingVehicle.setMileage(vehicle.getMileage());
        existingVehicle.setGearType(vehicle.getGearType());
        existingVehicle.setBatteryCapacity(vehicle.getBatteryCapacity());
        existingVehicle.setMaxSupport(vehicle.getMaxSupport());
        existingVehicle.setEnginePowerMax(vehicle.getEnginePowerMax());
        existingVehicle.setEnginePowerNominal(vehicle.getEnginePowerNominal());
        existingVehicle.setEngineTorque(vehicle.getEngineTorque());

        vehicleService.save(existingVehicle);
        return "redirect:/superAdmin/vehicles/" + vehicle.getId();
    }

    @GetMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return "redirect:/superAdmin/employees";
    }

    @GetMapping("/vehicles/{id}/delete")
    public String deleteVehicle(@PathVariable int id){
        vehicleService.delete(id);
        return "redirect:/superAdmin/vehicles";
    }

    @GetMapping("/users/add")
    public String addUser(Model model){
        model.addAttribute("user", new User());
        return "superAdmin/addUser";
    }

    @PostMapping("/users/add")
    public String addUser(@ModelAttribute("user") User user, @RequestParam("password") String newPassword) {
        // Encode the password
        if (!newPassword.isEmpty()) {
            String encodedPassword = passwordEncoder.encode(newPassword);
            user.setPassword(encodedPassword);
        }
        userService.save(user);
        return "redirect:/superAdmin/dashboard";
    }
}
