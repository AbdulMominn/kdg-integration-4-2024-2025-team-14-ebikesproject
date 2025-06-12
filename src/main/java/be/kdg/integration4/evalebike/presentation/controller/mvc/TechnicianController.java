package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.UserVehicleDTO;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.bikeTestDTO;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.BikeViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.CustomerViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.TestActivationViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.repository.PasswordSetupTokenRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import be.kdg.integration4.evalebike.service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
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
import org.xhtmlrenderer.layout.WhitespaceStripper;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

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
    private final TestBenchService testBenchService;
    private final MailService mailService;
    private final TestService testService;
    private final PasswordSetupTokenRepository passwordSetupTokenRepository;


    public TechnicianController(BCryptPasswordEncoder bCryptPasswordEncoder, UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, VehicleRepository vehicleRepository, TestReportService testReportService, TestBenchService testBenchService, MailService mailService, TestService testService, PasswordSetupTokenRepository passwordSetupTokenRepository) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.vehicleRepository = vehicleRepository;
        this.testReportService = testReportService;
        this.testBenchService = testBenchService;
        this.mailService = mailService;
        this.testService = testService;
        this.passwordSetupTokenRepository = passwordSetupTokenRepository;
    }

    @GetMapping("/home")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails , Model model , HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("userDetails", userDetails);
        return "technician/Home";
    }


    @PostMapping("/uploadCSV")
    @ResponseBody
    public ResponseEntity<String> uploadCSV(
            @RequestParam(value = "fileInput", required = false) MultipartFile file){

        try {
            if (file != null && !file.isEmpty()) {
                testReportService.processCSV(file);
                return ResponseEntity.ok("✅ CSV file uploaded and processed successfully.");
            }

            return ResponseEntity.badRequest().body("❌ File is missing or empty!");

        } catch (IOException e) {
            logger.error("❌ Error processing CSV file", e);
            return ResponseEntity.status(500).body("❌ Error processing file: " + e.getMessage());
        }
    }




    @GetMapping("/registerCustomer")
    public String registerCustomer(Model model, HttpServletRequest request) {
        logger.info("Displaying customer registration form.");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("user", new UserViewModel());
        return "technician/registerCustomer";
    }

    @PostMapping("/registerCustomer")
    public String registerCustomer(@ModelAttribute("user") @Valid CustomerViewModel customerViewModel,
                                   BindingResult bindingResult) {
        String email = customerViewModel.getEmail();
        logger.debug("Received customer registration request with email: {}", email);

        User existingUser = userService.getUserByEmail(email);
        if (existingUser != null) {
            logger.warn("Email already exists: {}", email);
            bindingResult.rejectValue("email", "error.user", "Email already exists");
        }

        if (bindingResult.hasErrors()) {
            logger.warn("Validation errors found during registration for email: {}", email);
            return "technician/registerCustomer";
        }

        try {
            User user = new User();
            user.setName(customerViewModel.getName());
            user.setEmail(email);
            user.setPhoneNumber(customerViewModel.getPhoneNumber());
            user.setAddress(customerViewModel.getAddress());
            user.setRole(Roles.CUSTOMER);

            userService.save(user);

            String token = UUID.randomUUID().toString();
            PasswordSetupToken setupToken = new PasswordSetupToken();
            setupToken.setToken(token);
            setupToken.setExpiry(LocalDateTime.now().plusHours(24));
            setupToken.setUser(user);
            passwordSetupTokenRepository.save(setupToken);


            logger.info("Customer registration successful for email: {}", email);

            // Send confirmation email with plain password
            String link = "http://bikes-team14.duckdns.org/set-password?token=" + token;

            String emailBody = """
<html>
  <body>
    <h3>Hello, %s!</h3>
    <p>Your account has been created. Click the link below to set your password:</p>
    <p><a href="%s">Set Your Password</a></p>
    <p>This link will expire in 24 hours.</p>
  </body>
</html>
""".formatted(user.getName(), link);

            mailService.sendEmail(email, "Set Your Password", emailBody, true);

//            mailService.sendEmail(email, "Welcome to Our EValBike Service", emailBody, true);

        } catch (Exception e) {
            logger.error("Error occurred during customer registration for email: {}. Exception: {}", email, e.getMessage(), e);
            bindingResult.rejectValue("email", "error.user", "An error occurred. Please try again.");
            return "technician/registerCustomer";
        }

        logger.info("Redirecting to bike registration page after successful customer registration.");
        return "redirect:/technician/assignBikeToCustomer";
    }

    @GetMapping("/registerBike")
    public String registerBike(Model model, HttpServletRequest request) {
        logger.debug("Accessed the registerBike GET endpoint");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("bike", new BikeViewModel());
        model.addAttribute("vehicleType", VehicleType.values());
        model.addAttribute("bikeSize", BikeSize.values());
        logger.debug("Added attributes to the model for bike registration");
        return "technician/registerBike";
    }


    @PostMapping("/registerBike")
    public String registerBike(@ModelAttribute("bike") @Valid BikeViewModel bikeViewModel,
                               BindingResult bindingResult,
                               Model model) {

        if (bindingResult.hasErrors()) {
            logger.error("Validation errors occurred: {}", bindingResult.getAllErrors());
            model.addAttribute("vehicleType", VehicleType.values());
            model.addAttribute("bikeSize", BikeSize.values());
            return "technician/registerBike";
        }
        Vehicle bike = new Vehicle();
        bike.setBrand(bikeViewModel.geteBikeBrand());
        bike.setModel(bikeViewModel.getModel());
        bike.setProductionYear(bikeViewModel.getProductionYear());
        bike.setVehicleType(bikeViewModel.getVehicleType());
        bike.setMotorType(bikeViewModel.getMotorType());
        bike.setBikeSize(bikeViewModel.getBikeSize());
        bike.setGearType(bikeViewModel.getGearType());
        bike.setBatteryCapacity(bikeViewModel.getBatteryCapacity());
        bike.setMaxSupport(bikeViewModel.getMaxSupport());
        bike.setEnginePowerMax(bikeViewModel.getEngineMaxPower());
        bike.setEnginePowerNominal(bikeViewModel.getEnginePowerNominal());
        bike.setEngineTorque(bikeViewModel.getEngineTorque());
        bike.setWheelPowerWatt(bikeViewModel.getWheelPowerWatt());
        logger.debug("Created new vehicle: {}", bike);
        vehicleRepository.save(bike);
        return "redirect:/technician/assignBikeToCustomer";
    }



    @GetMapping("/assignBikeToCustomer")
    public String assignBikeToCustomer(Model model, HttpServletRequest request) {
        model.addAttribute("bikes", vehicleService.findAllVehicles());
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));
        model.addAttribute("currentUri", request.getRequestURI());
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



    @GetMapping("/LiveData")
    public String showLivePage(Model model, HttpServletRequest request) {
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));
        model.addAttribute("currentUri", request.getRequestURI());
        return "technician/LiveData";
    }



    @GetMapping("/testCheckPage")
    public String showCheckPage(@AuthenticationPrincipal CustomUserDetails technician ,@RequestParam(required = false) Integer selected_customer,Model model, HttpServletRequest request) {
        List<User> customers= userService.getAllCustomers();
        List<UserVehicle> userVehicles = new ArrayList<>();
        if (selected_customer != null) {
            userVehicles= userVehicleService.getUserVehiclesByUserId(selected_customer);
        }
        int testBenchId=technician.getId();
        List<TestBench> testBench= testBenchService.getTestBenchesByUserId(testBenchId);
        model.addAttribute("customers", customers);
        model.addAttribute("bikes", userVehicles);
        model.addAttribute("testTypes", TestType.values());
        model.addAttribute("activationData", new TestActivationViewModel());
        model.addAttribute("TestBenches", testBench);
        model.addAttribute("currentUri", request.getRequestURI());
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

    @GetMapping("/userbikes")
    @ResponseBody
    public List<UserVehicleDTO> getUserBikes(@RequestParam int userId) {
        User user = userService.findById(userId);
        return user.getUserVehicles().stream()
                .map(uv -> new UserVehicleDTO(uv.getId(), uv.getChassisNumber()))
                .toList();
    }

    @GetMapping("/chassisnumber")
    @ResponseBody
    public List<bikeTestDTO> getTestID(@RequestParam String chassisNumber) {
        UserVehicle userVehicle = userVehicleService.findByChassisNumber(chassisNumber);
        if (userVehicle == null) {
            System.out.print("NULLLLL");
        }
        List<Test> tests = testService.findTestByUserVehicleId(userVehicle.getId());
        return tests.stream()
                .map(test -> new bikeTestDTO(test.getId()))
                .toList();
    }

    @GetMapping("/api/bikes")
    @ResponseBody
    public List<UserVehicle> getBikesForCustomer(@RequestParam int userId) {
        logger.debug("Get bikes for customer");
        logger.debug("Customer ID: " + userId);
        return userVehicleService.getBikesByUserId(userId);
    }
}
