package be.kdg.integration4.evalebike.service;


import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.repository.TestRepository;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TestService {

    private static final Logger logger = LoggerFactory.getLogger(TestService.class);

    private final RestTemplate restTemplate;
    private final TestRepository testRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;

    public TestService(RestTemplate restTemplate, TestRepository testRepository, VehicleRepository vehicleRepository, UserRepository userRepository) {
        this.restTemplate = restTemplate;
        this.testRepository = testRepository;
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
    }

    @Value("${testbench.api.key}")
    private String apiKey;

    private final String API_URL="https://testbench.raoul.dev/api/test";


    @Transactional
    public TestDto startTest(int vehicleId, int customerId, StartTestDto startTestDto) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId);

        if (vehicle == null) {
            throw new RuntimeException("Vehicle not found");
        }

        User customer = userRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        StartTestDto test = new StartTestDto(
                startTestDto.type(),
                vehicle.getBatteryCapacity(),
                vehicle.getMaxSupport(),
                vehicle.getEnginePowerMax(),
                vehicle.getEnginePowerNominal(),
                vehicle.getEngineTorque()
        );

        logger.debug("Starting test: {}", test);

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", apiKey);
        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL,
                HttpMethod.POST,
                new HttpEntity<>(test,headers),
                TestDto.class
        );

        return null;
    }

}
