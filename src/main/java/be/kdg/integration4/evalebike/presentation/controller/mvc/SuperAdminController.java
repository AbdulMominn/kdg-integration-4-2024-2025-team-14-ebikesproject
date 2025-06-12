package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dto.TestMetricsDTO;
import be.kdg.integration4.evalebike.repository.TestReportRepository;
import be.kdg.integration4.evalebike.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/superAdmin")
@PreAuthorize("hasRole('SUPERADMIN')")
public class SuperAdminController {
    private static final Logger logger = LoggerFactory.getLogger(SuperAdminController.class);

    private final UserService userService;
    private final VehicleService vehicleService;
    private final TestBenchService testBenchService;
    private final TestService testService;
    private final TestReportService testReportService;
    private final LogService logService;
    private final UserVehicleService userVehicleService;
    private final TestReportRepository testReportRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public SuperAdminController(UserService userService, VehicleService vehicleService, TestBenchService testBenchService, TestService testService, TestReportService testReportService, LogService logService, UserVehicleService userVehicleService, TestReportRepository testReportRepository,
                                BCryptPasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.testService = testService;
        this.testReportService = testReportService;
        this.logService = logService;
        this.userVehicleService = userVehicleService;
        this.testReportRepository = testReportRepository;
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

    @GetMapping("/vehicles")
    public String showVehicles(@RequestParam(required = false) String vehId,
                               @RequestParam(required = false) Integer productionYear,
                               @RequestParam(required = false) String vehModel,
                               @RequestParam(required = false) String brand,
                               @RequestParam(required = false) String vehicleType,
                               @RequestParam(required = false) String bikeSize,
                               @RequestParam(required = false) String bikeUserId,

                               @RequestParam(required = false) Integer batteryCapacity,
                               @RequestParam(required = false) Integer maxSupport,
                               @RequestParam(required = false) Integer enginePowerMax,
                               @RequestParam(required = false) Integer enginePowerNominal,
                               @RequestParam(required = false) Integer engineTorque,
                               @RequestParam(required = false) String motorType,
                               @RequestParam(required = false) String gearType,
                               Model model){

        List<Vehicle> vehicles = vehicleService.findVehiclesByEverything(
                vehId == null || vehId.isEmpty() ? null : Integer.parseInt(vehId),
                brand, vehModel,
                vehicleType == null || vehicleType.isEmpty() ? null : VehicleType.valueOf(vehicleType),
                motorType,
                bikeUserId == null || bikeUserId.isEmpty() ? null : Integer.parseInt(bikeUserId),
                productionYear,
                bikeSize == null || bikeSize.isEmpty() ? null : BikeSize.valueOf(bikeSize),
                batteryCapacity, maxSupport, enginePowerMax, enginePowerNominal, engineTorque,
                gearType);

        model.addAttribute("vehicles", vehicles);

        return "superAdmin/vehicles";
    }

    @GetMapping("/testBenches")
    public String showTestBenches(@RequestParam(required = false) String id,
                                  @RequestParam(required = false) String location,
                                  @RequestParam(required = false) String status,
                                  @RequestParam(required = false) String testId,
                                  @RequestParam(required = false) String userId,
                                  Model model){

        List<TestBench> testBenches = testBenchService.findTestBenchByEverything(
                id == null || id.isEmpty() ? null : Integer.parseInt(id),
                location,
                status == null || status.isEmpty() ? null : Status.valueOf(status),
                testId == null || testId.isEmpty() ? null : Integer.parseInt(testId),
                userId == null || userId.isEmpty() ? null : Integer.parseInt(userId));

        model.addAttribute("testBenches", testBenches);

        return "superAdmin/testBenches";
    }

    @GetMapping("/tests")
    public String showTests(@RequestParam(required = false) Integer testId,
                            @RequestParam(required = false) String externalTestId,
                            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime startTimestamp,
                            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime endTimestamp,
                            @RequestParam(required = false) String testType,
                            @RequestParam(required = false) String status,
                            @RequestParam(required = false) Integer testbenchId,
                            Model model) {

        List<Test> tests = testService.findTestByEverything(testId, externalTestId,
                startTimestamp == null ? null : Timestamp.valueOf(startTimestamp),
                endTimestamp == null ? null : Timestamp.valueOf(endTimestamp),
                testType == null || testType.isEmpty() ? null : TestType.valueOf(testType),
                status == null || status.isEmpty() ? null : Status.valueOf(status), testbenchId);

        model.addAttribute("tests", tests);
        return "superAdmin/tests";
    }

    @GetMapping("/logs")
    public String viewAllLogs(Model model) {
        List<Log> logs = logService.getAllLogs();
        model.addAttribute("logs", logs);
        return "superAdmin/logs";
    }

    @GetMapping("/logs/create")
    public String createLog(Model model,
                            Authentication authentication) {
        logService.save(new Log(
                "Test", "TESTING: testing the error logs", LocalDateTime.now(),
                LogSeverity.CRITICAL, LogType.ERROR,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));
        List<Log> logs = logService.getAllLogs();
        model.addAttribute("logs", logs);
        return "superAdmin/logs";
    }

    @GetMapping("/users/{id}")
    public String showUser(@PathVariable int id,
                           @RequestParam(required = false) String origin,
                           Model model){
        User user = userService.findById(id);
        List<TestBench> testBenches = testBenchService.findAllByUserEmpty();
        List<Vehicle> vehicles = vehicleService.findAllVehicles();
        model.addAttribute("user", user);
        model.addAttribute("origin", origin);
        model.addAttribute("availableVehicles", vehicles);
        model.addAttribute("availableTestBenches", testBenches);
        return "superAdmin/userDetails";
    }

    @GetMapping("/vehicles/{id}")
    public String showVehicle(@PathVariable int id, Model model){

        Vehicle vehicle = vehicleService.findById(id);

        model.addAttribute("vehicle", vehicle);
        return "superAdmin/vehicleDetails";
    }

    @GetMapping("/testBenches/{id}")
    public String showTestBench(@PathVariable int id, Model model){

        TestBench testBench = testBenchService.getTestBenchById(id);

        model.addAttribute("testBench", testBench);
        return "superAdmin/testBenchDetails";
    }

    @GetMapping("/tests/{id}")
    public String showTest(@PathVariable int id, Model model){
        Test test = testService.findTestById(id);

        model.addAttribute("test", test);
        return "superAdmin/testDetails";
    }

    @GetMapping("tests/testReport/{id}")
    public String report(@PathVariable int id, Model model) {
        System.out.println("id: " + id);
        UserVehicle userVehicle = userVehicleService.findById(id);
        Vehicle vehicle = userVehicle.getVehicle();
        System.out.println("id: " + id);
        model.addAttribute("vehicle", userVehicle.getVehicle());
        model.addAttribute("userVehicle", userVehicle);
        List<Test> tests = testReportRepository.findTestsAndReportsByUserVehicleId(id);
        System.out.println( "total tests "+tests.size());

        List<TestMetricsDTO> testMetricsList = new ArrayList<>();

        model.addAttribute("testMetricsList", testMetricsList);
        model.addAttribute("tests", tests);
        for (Test test : tests) {
            int testId = test.getId();

            double maxEnginePower = testReportService.getMaxEnginePower(testId);
            double originalEnginePower = vehicle.getEnginePowerMax();
            double enginePowerDeviation = Math.round(((originalEnginePower - maxEnginePower) / originalEnginePower) * 10000.0) / 100.0;

            double maxEngineTorque = testReportService.getMaxEngineTorque(testId);
            double originalTorque = vehicle.getEngineTorque();
            double engineTorqueDeviation = Math.round(((originalTorque - maxEngineTorque) / originalTorque) * 10000.0) / 100.0;

            double maxWheelPower = testReportService.getMaxWheelPower(testId);
            double originalWheelPower = vehicle.getWheelPowerWatt();
            double maxWheelPowerDeviation = Math.round(((originalWheelPower - maxWheelPower) / originalWheelPower) * 10000.0) / 100.0;

            double averageDeviation = (enginePowerDeviation + engineTorqueDeviation + maxWheelPowerDeviation) / 3;
            int testProcedureOverviewScore = (int)Math.round(100 - averageDeviation);

            double averageEnginePower = testReportService.getAverageEnginePower(testId);
            Double temperatureRange = testReportService.calculateTemperatureRange(testId);

            double availableCapacity = testReportService.findAvailableCapacity(testId);
            double originalCapacity = vehicle.getBatteryCapacity();

            double batteryHealth = 0.0;
            int batteryHealthScore =0;
            if (originalCapacity > 0) {
                batteryHealth = (availableCapacity / originalCapacity) * 100;
                batteryHealth = Math.round(batteryHealth * 100.0) / 100.0; // round to 2 decimal places
                batteryHealthScore = (int) Math.round(batteryHealth);

            }
            TestMetricsDTO testMetricsDTO = new TestMetricsDTO();
            testMetricsDTO.setTestId(test.getId());
            testMetricsDTO.setStartTimestamp(test.getStartTimestamp().toLocalDateTime());

            TestMetricsDTO dto = new TestMetricsDTO();
            dto.setTestId(testId);
            dto.setMaxEnginePower(maxEnginePower);
            dto.setEnginePowerDeviation(enginePowerDeviation);
            dto.setMaxEngineTorque(maxEngineTorque);
            dto.setEngineTorqueDeviation(engineTorqueDeviation);
            dto.setMaxWheelPower(maxWheelPower);
            dto.setMaxWheelPowerDeviation(maxWheelPowerDeviation);
            dto.setAverageEnginePower(averageEnginePower);
            dto.setTemperatureRange(temperatureRange != null ? temperatureRange : 0);
            dto.setTestProcedureOverviewScore(testProcedureOverviewScore);
            dto.setAvailableCapacity(availableCapacity);
            dto.setBatteryHealth(batteryHealth);
            dto.setBatteryHealthScore(batteryHealthScore);

            testMetricsList.add(dto);
        }
        model.addAttribute("testMetrics", testMetricsList);
        return "customer/report";
    }

    @GetMapping("/tests/testReport/{id}/pdf")
    public String showTestReportPDF(@PathVariable int id, Model model){
        TestReport testReport = testReportService.findReportById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Test Report not found"));

        model.addAttribute("vehicle", testReport.getTest().getUserVehicle().getVehicle());
        return "superAdmin/report";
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
        existingUser.setTestBenches(user.getTestBenches());
        existingUser.setUserVehicles(user.getUserVehicles());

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
        existingVehicle.setProductionYear(vehicle.getProductionYear());
        existingVehicle.setVehicleType(vehicle.getVehicleType());
        existingVehicle.setMotorType(vehicle.getMotorType());
        existingVehicle.setBikeSize(vehicle.getBikeSize());
        existingVehicle.setGearType(vehicle.getGearType());
        existingVehicle.setBatteryCapacity(vehicle.getBatteryCapacity());
        existingVehicle.setMaxSupport(vehicle.getMaxSupport());
        existingVehicle.setEnginePowerMax(vehicle.getEnginePowerMax());
        existingVehicle.setEnginePowerNominal(vehicle.getEnginePowerNominal());
        existingVehicle.setEngineTorque(vehicle.getEngineTorque());

        vehicleService.save(existingVehicle);
        return "redirect:/superAdmin/vehicles/" + vehicle.getId();
    }

    @PostMapping("/testBenches/{id}")
    public String updateTestBench(@PathVariable int id,
                             @ModelAttribute("testBench") TestBench testBench) {
        TestBench existingTestBench = testBenchService.getTestBenchById(testBench.getId());

        // Update fields
        existingTestBench.setLocation(testBench.getLocation());
        existingTestBench.setStatus(testBench.getStatus());

        testBenchService.save(existingTestBench);
        return "redirect:/superAdmin/testBenches/" + testBench.getId();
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

    @PostMapping("/testBenches/{id}/delete")
    public String deleteTestBench(@PathVariable int id){
        testBenchService.deleteTestBenchById(id);
        return "redirect:/superAdmin/testBenches";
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

        return user.getRole() == Roles.CUSTOMER ? "redirect:/superAdmin/customers" : "redirect:/superAdmin/employees";
    }

    @GetMapping("/vehicles/add")
    public String addVehicle(Model model){
        model.addAttribute("vehicle", new Vehicle());
        return "superAdmin/addVehicle";
    }

    @PostMapping("/vehicles/add")
    public String addVehicle(@ModelAttribute("vehicle") Vehicle vehicle){
        vehicleService.save(vehicle);
        return "redirect:/superAdmin/vehicles";
    }

    @GetMapping("/testBenches/add")
    public String addTestBench(Model model){
        model.addAttribute("testBench", new TestBench());
        model.addAttribute("technicians", userService.getAllByRole(Roles.TECHNICIAN));
        return "superAdmin/addTestBench";
    }

    @PostMapping("/testBenches/add")
    public String addTestBench(@ModelAttribute("testBench") TestBench testBench){
        testBench.setTest(null);
        testBenchService.save(testBench);
        return "redirect:/superAdmin/testBenches";
    }
}
