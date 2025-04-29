package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.BikeViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.TestActivationViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import be.kdg.integration4.evalebike.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.validation.Valid;

//new
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/technician")
public class TechnicianController {

    private final UserService userService;
    private final VehicleService vehicleService;
    private static final Logger logger = LoggerFactory.getLogger(TechnicianController.class);  // Logger instance
    private final UserVehicleService userVehicleService;
    private final VehicleRepository vehicleRepository;
    private final TestReportService testReportService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;


    public TechnicianController(UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, VehicleRepository vehicleRepository, TestReportService testReportService, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.vehicleRepository = vehicleRepository;
        this.testReportService = testReportService;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @GetMapping("/home")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails , Model model ) {
        model.addAttribute("userDetails", userDetails);
        return "technician/Home";
    }

    @PostMapping("/uploadCSV")
    public String uploadCSV(@RequestParam("csvFile") MultipartFile file) {
        System.out.println("Received file upload request for file: " + file.getOriginalFilename());
        if (file.isEmpty()) {
            return "File is empty!";
        }
        try {
            testReportService.processCSV(file);
            System.out.println("CSV file processed successfully");
        } catch (IOException e) {
            logger.error("Error processing CSV file: {}", e.getMessage());
            e.printStackTrace();
        }
        return "redirect:/technician/home";
    }



    @GetMapping("/LiveData")
    public String showLivePage() {

        return "technician/LiveData";
    }

    @GetMapping("/testCheckPage")
    public String showCheckPage(@AuthenticationPrincipal CustomUserDetails technician ,Model model) {
        List<User> customers= userService.getAllCustomers();
        List<Vehicle> vehicles= vehicleService.findAllVehicles();
        int testBenchId=technician.getId();
        System.out.println(testBenchId + "TECH ID TEMP HUZAIFA PROB");
//        TestBench testBench= testBenchService.getTestBenchById(testBenchId);
        model.addAttribute("customers", customers);
        model.addAttribute("bikes", vehicles);
        model.addAttribute("testTypes", TestType.values());
        model.addAttribute("activationData", new TestActivationViewModel());
//        model.addAttribute("TestBench", testBenchService.getAllTestBenches());
        logger.debug("Attributes loaded: {}", model);
        return "technician/testCheckPage";
    }

    @PostMapping("/testCheckPage")
    public String showCheckPage(@ModelAttribute TestActivationViewModel viewModel) {
        logger.debug("Customer ID: " + viewModel.getCustomerId());
        logger.debug("Bike ID: " + viewModel.getBikeId());
        logger.debug("Test Type: " + viewModel.getTestType());
        return "redirect:/technician/testCheckPage";
    }

    @GetMapping("/api/bikes")
    @ResponseBody
    public List<UserVehicle> getBikesForCustomer(@RequestParam int userId) {
        logger.debug("Get bikes for customer");
        logger.debug("Customer ID: " + userId);
        return userVehicleService.getBikesByUserId(userId);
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
            user.setPassword(bCryptPasswordEncoder.encode(userViewModel.getPassword()));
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

    @GetMapping("/registerBike")
    public String registerBike(Model model) {
        logger.debug("Accessed the registerBike GET endpoint");
        model.addAttribute("bike", new BikeViewModel());
        model.addAttribute("users", userService.getAllCustomers());
        model.addAttribute("vehicleType", VehicleType.values());
        model.addAttribute("bikeSize", BikeSize.values());
        logger.debug("Added attributes to the model for bike registration");
        return "technician/registerBike";
    }

    @GetMapping("/assignBikeToCustomer")
    public String assignBikeToCustomer(Model model) {
        model.addAttribute("bikes", vehicleService.findAllVehicles());
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));
        return "technician/AssignBikeToCustomer";
    }
    @PostMapping("/assignBikes")
    public String assignBikes(@RequestParam int SelectedCustomer, @RequestParam int bikeId, @RequestParam String chassisnumber, @RequestParam int mileage) {
        Vehicle bike = vehicleService.findById(bikeId);
        User customer = userService.findById(SelectedCustomer);
        UserVehicle vehicle = new UserVehicle();
        vehicle.setUser(customer);
        vehicle.setVehicle(bike);
        vehicle.setChassisNumber(chassisnumber);
        vehicle.setMileage(mileage);
        userVehicleService.save(vehicle);

        return "redirect:/technician/assignBikeToCustomer";
    }


@PostMapping("/registerBike")
public String registerBike(@ModelAttribute("bike") @Valid BikeViewModel bikeViewModel,
                           BindingResult bindingResult,
                           Model model) {
    int userId = bikeViewModel.getCustomerId();

    logger.debug("Accessed the registerBike POST endpoint with user ID: {}", userId);

    if (bindingResult.hasErrors()) {
        logger.error("Validation errors occurred: {}", bindingResult.getAllErrors());
        model.addAttribute("users", userService.getAllCustomers());
        model.addAttribute("vehicleType", VehicleType.values());
        model.addAttribute("bikeSize", BikeSize.values());
        return "technician/registerBike";
    }

    User user = userService.findById(userId);
    if (user == null) {
        logger.error("User with ID {} does not exist", userId);
        bindingResult.rejectValue("customerId", "error.user", "Customer does not exist");
        model.addAttribute("users", userService.getAllCustomers());
        return "technician/registerBike";
    }


//    Vehicle existingVehicle = vehicleRepository.findByChassisNumber(bikeViewModel.getChassisNumber());
//    if (existingVehicle != null) {
//        logger.error("Vehicle with chassis number {} already exists", bikeViewModel.getChassisNumber());
//        bindingResult.rejectValue("chassisNumber", "error.chassisNumber", "Chassis number already exists");
//        model.addAttribute("users", userService.getAllCustomers());
//        return "technician/registerBike";
//    }

    Vehicle bike = new Vehicle();
    bike.setBrand(bikeViewModel.geteBikeBrand());
    bike.setModel(bikeViewModel.getModel());
   // bike.setChassisNumber(bikeViewModel.getChassisNumber());
    bike.setProductionYear(bikeViewModel.getProductionYear());
    bike.setVehicleType(bikeViewModel.getVehicleType());
    bike.setMotorType(bikeViewModel.getMotorType());
    bike.setBikeSize(bikeViewModel.getBikeSize());
   // bike.setMileage(bikeViewModel.getMileage());
    bike.setGearType(bikeViewModel.getGearType());
    bike.setBatteryCapacity(bikeViewModel.getBatteryCapacity());
    bike.setMaxSupport(bikeViewModel.getMaxSupport());
    bike.setEnginePowerMax(bikeViewModel.getEngineMaxPower());
    bike.setEnginePowerNominal(bikeViewModel.getEnginePowerNominal());
    bike.setEngineTorque(bikeViewModel.getEngineTorque());
    logger.debug("Created new vehicle: {}", bike);
    vehicleRepository.save(bike);
    UserVehicle userVehicle = new UserVehicle();
    userVehicle.setUser(user);
    userVehicle.setVehicle(bike);
    userVehicleService.save(userVehicle);

    logger.info("UserVehicle saved successfully for user ID: {}", userId);

    return "redirect:/technician/testCheckPage";
}
}
