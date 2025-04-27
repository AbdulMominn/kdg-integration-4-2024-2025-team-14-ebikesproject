package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.service.TestService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/test")
public class TestApiController {

    private final Logger logger = LoggerFactory.getLogger(TestApiController.class);
    private final TestService testService;

    public TestApiController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping
    public ResponseEntity<TestDto> startTest(
            @RequestParam("bikeId") int bikeId,
            @RequestParam("customerId") int customerId,
            @RequestBody StartTestDto startTestDto) {

        logger.debug("Starting test for bikeId={}, customerId={}", bikeId, customerId);
        logger.debug("StartTestDto: {}", startTestDto);

        try {
            TestDto testDto = testService.startTest(bikeId, customerId, startTestDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(testDto);
        } catch (Exception e) {
            logger.error("Error starting test", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{testId}")
    public ResponseEntity<TestDto> getTestStatus(@PathVariable String testId) {
        logger.debug("Fetching test status for testId={}", testId);

        try {
            TestDto testDto = testService.getTestStatus(testId);
            if (testDto != null) {
                return ResponseEntity.ok(testDto);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            logger.error("Error fetching test status", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{testId}/report")
    public ResponseEntity<Resource> downloadTestReport(@PathVariable String testId) {
        logger.debug("Downloading report for testId={}", testId);

        try {
            return testService.downloadTestReport(testId);
        } catch (Exception e) {
            logger.error("Error downloading report", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
