package be.kdg.integration4.evalebike.presentation.controller.mvc;


import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import be.kdg.integration4.evalebike.presentation.controller.api.dtos.TestDto;
import be.kdg.integration4.evalebike.service.TestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/test")
public class TestApiController {

    Logger logger = LoggerFactory.getLogger(TestApiController.class);
    private final TestService testService;

    public TestApiController(TestService testService) {
        this.testService = testService;
    }

    //Endpoint to start a test
    @PostMapping
    public ResponseEntity<TestDto> createTest(
            @RequestParam("bikeId") int bikeId,
            @RequestParam("customerId") int customerId,
            @RequestBody StartTestDto startTestDto) {
        logger.debug("Starting test");
        try{
            // Call service to start the test and get response
            // from external API
            TestDto testDto = testService.startTest(bikeId, customerId, startTestDto);
            return new ResponseEntity<>(testDto, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Endpoint to get the test status
    /// TestRequestDTO ----------->  StartTestDto
    /// TestResponseDTO ------------> TestDto
    @GetMapping("/{testId}")
    public ResponseEntity<TestDto> getTest(@PathVariable String testId) {
        logger.debug("Get test Status");
        try{
            TestDto testDto= testService.getTestStatus(testId);
            if(testDto==null){
                return ResponseEntity.ok(testDto);
            }else{
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    //Endpoint to download the test report (CSV)
    @GetMapping("/{testId}/report")
    public ResponseEntity<Resource> getReport(@PathVariable String testId) {
        logger.debug("Get report");
        try{
            return testService.downloadTestReport(testId);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }







}
