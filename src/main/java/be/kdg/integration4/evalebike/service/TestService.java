package be.kdg.integration4.evalebike.service;


import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.repository.TestRepository;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import java.util.UUID;

@Service
public class TestService {
    private final RestTemplate restTemplate;
    private final String API_URL = "https://testbench.raoul.dev/api/test";
    private final String API_KEY = "0ca5f607-8c40-4259-b033-2fd61aa05c0b";
    private final TestRepository testRepository;

    public TestService(RestTemplate restTemplate, TestRepository testRepository) {
        this.restTemplate = restTemplate;
        this.testRepository = testRepository;
    }

    public TestDto startTest(StartTestDto startTestDto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Api-Key", API_KEY);
        HttpEntity<StartTestDto> requestEntity = new HttpEntity<>(startTestDto, headers);
        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL,
                HttpMethod.POST,
                requestEntity,
                TestDto.class
        );

        return response.getBody();
    }


    public TestDto getTestById(UUID testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", API_KEY);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        ResponseEntity<TestDto> response = restTemplate.exchange(
                API_URL + "/" + testId,
                HttpMethod.GET,
                requestEntity,
                TestDto.class
        );
        return response.getBody();
    }
}
