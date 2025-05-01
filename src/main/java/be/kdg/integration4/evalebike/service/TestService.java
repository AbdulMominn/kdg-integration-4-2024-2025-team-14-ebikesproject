package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.repository.TestBenchRepository;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class TestService {
    private static final Logger logger = LoggerFactory.getLogger(TestService.class);

    private final RestTemplate restTemplate;
    private final TestRepository testRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final TestBenchRepository testBenchRepository;

    @Value("${api.key}")
    private String apiKey;
    private static final String API_URL = "https://testbench.raoul.dev/api/test";

    public TestService(RestTemplate restTemplate,
                       TestRepository testRepository,
                       VehicleRepository vehicleRepository,
                       UserRepository userRepository,
                       TestBenchRepository testBenchRepository) {
        this.restTemplate = restTemplate;
        this.testRepository = testRepository;
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.testBenchRepository = testBenchRepository;
    }

    @Transactional
    public TestDto startTest(int vehicleId, int customerId, StartTestDto startTestDto) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId);
        if (vehicle == null) throw new RuntimeException("Vehicle not found");

        User user = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User technician = userRepository.findByEmail(email);



//        TestBench testBench = testBenchRepository.findByUser_IdAndVehicle_Id(customerId, vehicleId)
//                .orElseGet(() -> {
//                    logger.warn("No existing test bench found. Creating new one...");
//                    TestBench newBench = new TestBench();
//                    newBench.setUser(technician);
//                    newBench.setVehicle(vehicle);
//                    return testBenchRepository.save(newBench);
//                });

        StartTestDto requestDto = new StartTestDto(
                startTestDto.type(),
                vehicle.getBatteryCapacity(),
                vehicle.getMaxSupport(),
                vehicle.getEnginePowerMax(),
                vehicle.getEnginePowerNominal(),
                vehicle.getEngineTorque()
        );

        logger.debug("Sending test start request: {}", requestDto);

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL,
                HttpMethod.POST,
                new HttpEntity<>(requestDto, headers),
                TestDto.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null || response.getBody().id() == null) {
            throw new RuntimeException("Failed to start test on the test bench");
        }

        String externalId = response.getBody().id();
        logger.info("Test started with external ID: {}", externalId);

        Test test = new Test();
        //test.setTestbench(testBench);
        test.setStartTimestamp(Timestamp.valueOf(LocalDateTime.now()));
        test.setTestType(TestType.valueOf(startTestDto.type()));
        test.setStatus(Status.PENDING);
        test.setExternalTestId(externalId);

        Test savedTest = testRepository.save(test);

        startPollingTestStatus(savedTest);

        return response.getBody();
    }

    private void startPollingTestStatus(Test test) {
        new Thread(() -> {
            try {
                while (true) {
                    TestDto testStatus = getTestStatus(test.getExternalTestId());

                    if (testStatus != null && "COMPLETED".equalsIgnoreCase(testStatus.state())) {
                        updateTestStatusInDb(test.getExternalTestId(), Status.COMPLETED);
                        logger.info("Test {} completed.", test.getExternalTestId());

                        downloadTestReport(test.getExternalTestId());
                        break;
                    } else {
                        logger.debug("Test {} still in progress...", test.getExternalTestId());
                        Thread.sleep(5000);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Polling interrupted: {}", e.getMessage());
            } catch (Exception e) {
                logger.error("Error while polling test status: {}", e.getMessage());
            }
        }).start();
    }

    public TestDto getTestStatus(String testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL + "/{testId}",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TestDto.class,
                testId
        );
        return response.getBody();
    }

    private void updateTestStatusInDb(String testId, Status status) {
        Test test = testRepository.findByExternalTestId(testId)
                .orElseThrow(() -> new RuntimeException("Test not found in database"));
        test.setStatus(status);
        test.setEndTimestamp(Timestamp.valueOf(LocalDateTime.now()));
        testRepository.save(test);
    }

    public ResponseEntity<Resource> downloadTestReport(String testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        byte[] csv = restTemplate.exchange(
                API_URL + "/" + testId + "/report",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                byte[].class
        ).getBody();

        ByteArrayResource resource = new ByteArrayResource(csv);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }

    @Transactional
    public List<Test> findTestByEverything(Integer testId,
                                     String externalTestId,
                                     Timestamp startTimestamp,
                                     Timestamp endTimestamp,
                                     TestType testType,
                                     Status status,
                                     Integer testBenchId){
        List<Test> tests = testRepository.findTestsByFilters(testId, externalTestId, startTimestamp, endTimestamp, testType, status, testBenchId);

        tests.forEach(t -> {
            t.getTestbench().getId();
        });

        return tests;
    }
}
