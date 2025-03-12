package be.kdg.integration4.evalebike.presentation.controller.api;


import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.service.TestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@RestController
@RequestMapping("/api/tests")
public class TestController {
    private static final Logger logger = LoggerFactory.getLogger(TestController.class);
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping("/start")
    public TestDto startTest(@RequestBody StartTestDto startTestDto) {
        return testService.startTest(startTestDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestDto> getTestById(@PathVariable UUID id) {
        TestDto testDto = testService.getTestById(id);
        if (testDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(testDto);
    }


    @GetMapping("/test/{id}")
    public String getTest(@PathVariable UUID id, Model model) {
        TestDto testDto = testService.getTestById(id);
        logger.info("TestDto object: {}", testDto);
        model.addAttribute("testDto", testDto);
        return "test";
    }

}
