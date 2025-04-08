package be.kdg.integration4.evalebike.service;


import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.repository.TestBenchRepository;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TestService {

    private static final Logger logger = LoggerFactory.getLogger(TestService.class);

    private final RestTemplate restTemplate;
    private final TestRepository testRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final TestBenchRepository testBenchRepository;

    public TestService(RestTemplate restTemplate, TestRepository testRepository, VehicleRepository vehicleRepository, UserRepository userRepository, TestBenchRepository testBenchRepository) {
        this.restTemplate = restTemplate;
        this.testRepository = testRepository;
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.testBenchRepository = testBenchRepository;
    }

    @Value("${testbench.api.key}")
    private String apiKey;

    private final String API_URL= "https://testbench.raoul.dev/api/test";

    /// TestRequestDTO ----------->  StartTestDto
    /// TestResponseDTO ------------> TestDto


    @Transactional
    public TestDto startTest(int vehicleId, int customerId,
                             StartTestDto startTestDto) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId);

        if (vehicle == null) {
            throw new RuntimeException("Vehicle not found");
        }
         User user = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find the testbench for this user and vehicle
        TestBench testBench = testBenchRepository.findByUser_IdAndVehicle_Id(customerId,vehicleId)
                .orElseThrow(() -> new RuntimeException("TestBench not found"));

        StartTestDto requestDTO = new StartTestDto(
                startTestDto.type(),
                vehicle.getBatteryCapacity(),
                vehicle.getMaxSupport(),
                vehicle.getEnginePowerMax(),
                vehicle.getEnginePowerNominal(),
                vehicle.getEngineTorque()
        );

        logger.debug("Starting test: {}", requestDTO);

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", apiKey);
        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL,
                HttpMethod.POST,
                new HttpEntity<>(requestDTO,headers),
                TestDto.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null || response.getBody().id() == null) {
            throw new RuntimeException("Failed to start test on test bench");
        }

        String externalId= response.getBody().id();
        logger.debug("Test Started with ID: {}", externalId);

        Test test = new Test();
        test.setTestbench(testBench);
        test.setStartTimestamp(Timestamp.valueOf(LocalDateTime.now()));
        test.setTestType(TestType.valueOf(startTestDto.type()));
        test.setStatus(Status.PENDING);
        test.setExternalTestId(externalId);

        Test savedTest= testRepository.save(test);

        // Start polling for test status in the background
        startPollingTestStatus(savedTest);
        return response.getBody();
    }

    //Poll the test status every few seconds

    private void startPollingTestStatus(Test test) {
        new Thread(() -> {
            try {
                while (true) {
                    // Get the test status (you can call your external API here)
                    TestDto testStatus = getTestStatus(test.getExternalTestId());

                    if (testStatus != null && "COMPLETED".equals(testStatus.state())) {
                        // Update test status in the database once it's completed
                        updateTestStatusInDb(test.getExternalTestId(), Status.COMPLETED);
                        logger.info("Test {} completed.", test.getExternalTestId());

                        // Once completed, retrieve the report
                        downloadTestReport(test.getExternalTestId());
                        break;
                    } else {
                        logger.info("Test {} is still in progress...", test.getExternalTestId());
                        Thread.sleep(5000); // Poll every 5 seconds
                    }
                }
            } catch (InterruptedException e) {
                // Handle interruption gracefully
                Thread.currentThread().interrupt();
                logger.error("Polling was interrupted while waiting for test to finish: {}", e.getMessage());
            } catch (Exception e) {
                // Log any other unexpected errors
                logger.error("Error while waiting for test to finish: {}", e.getMessage());
            }
        }).start();
    }


    // Get the current status of the test from the external API
    public TestDto getTestStatus(String externalId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", apiKey);
        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL+"/{testId}",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TestDto.class,
                externalId
        );
        return response.getBody();
    }


    // Update the status of the test in the database
    private void updateTestStatusInDb(String testId, Status status) {
        Test test = testRepository.findByExternalTestId(testId).orElseThrow(() -> new RuntimeException("Test not found"));
        test.setStatus(status);
        test.setEndTimestamp(Timestamp.valueOf(LocalDateTime.now()));
        testRepository.save(test);
    }

    // Download the test report (CSV) from the external test bench API
    public ResponseEntity<Resource> downloadTestReport(String testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", apiKey);
        byte[] csv= restTemplate.exchange(
                API_URL+"/"+testId+"/report",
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
}
