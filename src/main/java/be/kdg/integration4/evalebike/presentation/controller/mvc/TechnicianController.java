package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.UserVehicleDTO;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.bikeTestDTO;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.BikeViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.TestActivationViewModel;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import be.kdg.integration4.evalebike.service.*;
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
import java.util.ArrayList;
import java.util.List;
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


    public TechnicianController(BCryptPasswordEncoder bCryptPasswordEncoder, UserService userService, VehicleService vehicleService, UserVehicleService userVehicleService, VehicleRepository vehicleRepository, TestReportService testReportService, TestBenchService testBenchService, MailService mailService, TestService testService) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.userVehicleService = userVehicleService;
        this.vehicleRepository = vehicleRepository;
        this.testReportService = testReportService;
        this.testBenchService = testBenchService;
        this.mailService = mailService;
        this.testService = testService;
    }

    @GetMapping("/home")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails , Model model ) {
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
    public String registerCustomer(Model model) {
        logger.info("Displaying customer registration form.");
        model.addAttribute("user", new UserViewModel());
        return "technician/registerCustomer";
    }

    @PostMapping("/registerCustomer")
    public String registerCustomer(@ModelAttribute("user") @Valid UserViewModel userViewModel,
                                   BindingResult bindingResult) {
        String email = userViewModel.getEmail();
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
            user.setName(userViewModel.getName());
            user.setEmail(email);
            user.setPhoneNumber(userViewModel.getPhoneNumber());
            user.setAddress(userViewModel.getAddress());

            String rawPassword = userViewModel.getPassword(); // store plain password
            String encodedPassword = bCryptPasswordEncoder.encode(rawPassword);
            user.setPassword(encodedPassword);

            user.setRole(Roles.CUSTOMER);
            userService.save(user);
            logger.info("Customer registration successful for email: {}", email);

            // Send confirmation email with plain password
            String emailBody = """
<html>
  <head>
    <style>
      body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 20px;
      }
      h3 {
        color: #333333;
      }
      p {
        font-size: 16px;
        color: #555555;
      }
      .password-box {
        background-color: #f1f1f1;
        padding: 10px;
        font-size: 18px;
        font-weight: bold;
        border-radius: 5px;
        display: inline-block;
        margin-top: 10px;
      }
      .footer {
        margin-top: 30px;
        font-size: 12px;
        color: #999999;
        text-align: center;
      }
    </style>
  </head>
  <body>
    <h3>Welcome, %s!</h3>
    <p>Your registration was successful. Thank you for joining us!</p>
    <p>Your password is:</p>
    <div class="password-box">%s</div>
    <div class="footer">
    Please change your password after your first login.<br>
    &copy; 2025 EValBike. All rights reserved.
    </div>
  </body>
</html>
""".formatted(user.getName(), rawPassword);
            mailService.sendEmail(email, "Welcome to Our EValBike Service", emailBody, true);

        } catch (Exception e) {
            logger.error("Error occurred during customer registration for email: {}. Exception: {}", email, e.getMessage(), e);
            bindingResult.rejectValue("email", "error.user", "An error occurred. Please try again.");
            return "technician/registerCustomer";
        }

        logger.info("Redirecting to bike registration page after successful customer registration.");
        return "redirect:/technician/assignBikeToCustomer";
    }

    @GetMapping("/registerBike")
    public String registerBike(Model model) {
        logger.debug("Accessed the registerBike GET endpoint");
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








    @GetMapping("/LiveData")
    public String showLivePage(Model model) {
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));

        return "technician/LiveData";
    }









    @GetMapping("/testCheckPage")
    public String showCheckPage(@AuthenticationPrincipal CustomUserDetails technician ,@RequestParam(required = false) Integer selected_customer,Model model) {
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
        model.addAttribute("TestBenches", testBench );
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
