package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.BikeViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import be.kdg.integration4.evalebike.service.UserService;
import be.kdg.integration4.evalebike.service.UserVehicleService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/technician")
public class TechnicianController {

    private final UserService userService;
    private final VehicleService vehicleService;
    private static final Logger logger = LoggerFactory.getLogger(TechnicianController.class);  // Logger instance
    private final UserVehicleService userVehicleService;
    private final VehicleRepository vehicleRepository;


    public TechnicianController(UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, VehicleRepository vehicleRepository) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.vehicleRepository = vehicleRepository;
    }

    @GetMapping("/home")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails , Model model ) {
        model.addAttribute("userDetails", userDetails);
        return "technician/Home";
    }

    @GetMapping("/LiveData")
    public String showLivePage(Model model) {

        return "technician/LiveData";
    }

    @GetMapping("/testCheckPage")
    public String showCheckPage(Model model) {
        return "technician/testCheckPage";
    }

    @GetMapping("/registerCustomer")
    public String registerCustomer(Model model) {
        logger.info("Displaying customer registration form.");
        model.addAttribute("user", new UserViewModel());
        return "technician/registerCustomer";
    }

    @PostMapping("/registerCustomer")
    public String registerCustomer(@ModelAttribute("user") @Valid UserViewModel userViewModel,
                                   BindingResult bindingResult) {
        logger.debug("Received customer registration request with email: {}", userViewModel.getEmail());  // Log submitted data at debug level

        User existingUser = userService.getUserByEmail(userViewModel.getEmail());
        if (existingUser != null) {
            logger.warn("Email already exists: {}", userViewModel.getEmail());
            bindingResult.rejectValue("email", "error.user", "Email already exists");
        }

        if (bindingResult.hasErrors()) {
            logger.warn("Validation errors found during registration for email: {}", userViewModel.getEmail());
            return "technician/registerCustomer";
        }

        try {
            User user = new User();
            user.setName(userViewModel.getName());
            user.setEmail(userViewModel.getEmail());
            user.setPhoneNumber(userViewModel.getPhoneNumber());
            user.setAddress(userViewModel.getAddress());
            user.setPassword(userViewModel.getPassword());
            user.setRole(Roles.CUSTOMER);
            userService.save(user);
            logger.info("Customer registration successful for email: {}", userViewModel.getEmail());  // Log on successful registration
        } catch (Exception e) {
            logger.error("Error occurred during customer registration for email: {}. Exception: {}",
                    userViewModel.getEmail(), e.getMessage(), e);
            bindingResult.rejectValue("email", "error.user", "Email already exists");
            return "technician/registerCustomer";
        }
        logger.info("Redirecting to bike registration page after successful customer registration.");
        return "redirect:/technician/registerBike";
    }

//    @PostMapping("/registerBike")
//    public String registerBike(@ModelAttribute("bike") @Valid BikeViewModel bikeViewModel,
//                           BindingResult bindingResult,
//                           Model model) {
//    // Retrieve userId from the BikeViewModel (similar to how you retrieve watch IDs)
//    int userId = bikeViewModel.getCustomerId();
//
//    logger.debug("Accessed the registerBike POST endpoint with user ID: {}", userId);
//
//    if (bindingResult.hasErrors()) {
//        logger.error("Validation errors occurred: {}", bindingResult.getAllErrors());
//        model.addAttribute("users", userService.getAllCustomers());
//        return "technician/registerBike";
//    }
//
//    User user = userService.findById(userId);
//    if (user == null) {
//        logger.error("User with ID {} does not exist", userId);
//        bindingResult.rejectValue("customerId", "error.user", "Customer does not exist");
//        model.addAttribute("users", userService.getAllCustomers());
//        return "technician/registerBike";
//    }
//
//
//    // Create the new vehicle (bike)
//    Vehicle bike = new Vehicle();
//    bike.setBrand(bikeViewModel.geteBikeBrand());
//    bike.setModel(bikeViewModel.getModel());
//    bike.setChassisNumber(bikeViewModel.getChassisNumber());
//    bike.setProductionYear(bikeViewModel.getProductionYear());
//    bike.setVehicleType(bikeViewModel.getVehicleType());
//    bike.setMotorType(bikeViewModel.getMotorType());
//    bike.setBikeSize(bikeViewModel.getBikeSize());
//    bike.setMileage(bikeViewModel.getMileage());
//    bike.setGearType(bikeViewModel.getGearType());
//    bike.setBatteryCapacity(bikeViewModel.getBatteryCapacity());
//    bike.setMaxSupport(bikeViewModel.getMaxSupport());
//    bike.setEnginePowerMax(bikeViewModel.getEngineMaxPower());
//    bike.setEnginePowerNominal(bikeViewModel.getEnginePowerNominal());
//    bike.setEngineTorque(bikeViewModel.getEngineTorque());
//    logger.debug("Created new vehicle: {}", bike);
//// Save the vehicle (bike) entity first
//    vehicleRepository.save(bike);  // Assuming vehicleRepository is your JPA repository for the Vehicle entity
//    // Now, create the UserVehicle entity and set the relationship
//    UserVehicle userVehicle = new UserVehicle();
//    userVehicle.setUser(user);
//    userVehicle.setVehicle(bike);  // The bike is now a persisted entity
//    userVehicleService.save(userVehicle);
//
//    logger.info("UserVehicle saved successfully for user ID: {}", userId);
//
//    return "redirect:/technician/testCheckPage";
//}
@PostMapping("/registerBike")
public String registerBike(@ModelAttribute("bike") @Valid BikeViewModel bikeViewModel,
                           BindingResult bindingResult,
                           Model model) {
    // Retrieve userId from the BikeViewModel (similar to how you retrieve watch IDs)
    int userId = bikeViewModel.getCustomerId();

    logger.debug("Accessed the registerBike POST endpoint with user ID: {}", userId);

    if (bindingResult.hasErrors()) {
        logger.error("Validation errors occurred: {}", bindingResult.getAllErrors());
        model.addAttribute("users", userService.getAllCustomers());
        return "technician/registerBike";
    }

    User user = userService.findById(userId);
    if (user == null) {
        logger.error("User with ID {} does not exist", userId);
        bindingResult.rejectValue("customerId", "error.user", "Customer does not exist");
        model.addAttribute("users", userService.getAllCustomers());
        return "technician/registerBike";
    }

    // Check if a vehicle with the same chassis number already exists
    Vehicle existingVehicle = vehicleRepository.findByChassisNumber(bikeViewModel.getChassisNumber());
    if (existingVehicle != null) {
        logger.error("Vehicle with chassis number {} already exists", bikeViewModel.getChassisNumber());
        bindingResult.rejectValue("chassisNumber", "error.chassisNumber", "Chassis number already exists");
        model.addAttribute("users", userService.getAllCustomers());
        return "technician/registerBike";
    }

    // Create the new vehicle (bike)
    Vehicle bike = new Vehicle();
    bike.setBrand(bikeViewModel.geteBikeBrand());
    bike.setModel(bikeViewModel.getModel());
    bike.setChassisNumber(bikeViewModel.getChassisNumber());
    bike.setProductionYear(bikeViewModel.getProductionYear());
    bike.setVehicleType(bikeViewModel.getVehicleType());
    bike.setMotorType(bikeViewModel.getMotorType());
    bike.setBikeSize(bikeViewModel.getBikeSize());
    bike.setMileage(bikeViewModel.getMileage());
    bike.setGearType(bikeViewModel.getGearType());
    bike.setBatteryCapacity(bikeViewModel.getBatteryCapacity());
    bike.setMaxSupport(bikeViewModel.getMaxSupport());
    bike.setEnginePowerMax(bikeViewModel.getEngineMaxPower());
    bike.setEnginePowerNominal(bikeViewModel.getEnginePowerNominal());
    bike.setEngineTorque(bikeViewModel.getEngineTorque());
    logger.debug("Created new vehicle: {}", bike);

    // Save the vehicle (bike) entity first
    vehicleRepository.save(bike);  // Assuming vehicleRepository is your JPA repository for the Vehicle entity

    // Now, create the UserVehicle entity and set the relationship
    UserVehicle userVehicle = new UserVehicle();
    userVehicle.setUser(user);
    userVehicle.setVehicle(bike);  // The bike is now a persisted entity
    userVehicleService.save(userVehicle);

    logger.info("UserVehicle saved successfully for user ID: {}", userId);

    return "redirect:/technician/testCheckPage";
}


}
