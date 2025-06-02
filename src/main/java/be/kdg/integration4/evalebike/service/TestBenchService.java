package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.*;
import be.kdg.integration4.evalebike.repository.TestBenchRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TestBenchService {
    private static final Logger logger = LoggerFactory.getLogger(TestBenchService.class);
    private final TestBenchRepository testBenchRepository;
    private final LogService logService;
    private final UserService userService;

    public TestBenchService(TestBenchRepository testBenchRepository, LogService logService, UserService userService) {
        this.testBenchRepository = testBenchRepository;
        this.logService = logService;
        this.userService = userService;
    }


    public List<TestBench> getAllTestBenches() {
        return testBenchRepository.findAll();
    }



    @Transactional
    public TestBench getTestBenchById(int id) {
        TestBench t = testBenchRepository.findTestBenchById(id);

        if (t.getTest() != null){
            t.getTest().forEach(test -> {
                test.getTestType();
            });
        }
        if (t.getUser() != null) {
            t.getUser().getName();
        }
        if (t.getTest() != null) {
            t.getTest().forEach(te -> {
                te.getId();
                if (te.getUserVehicle() != null) { //changed by momin cuz was a mistake in a repo by  hasham
                    te.getUserVehicle().getId();
                    te.getUserVehicle().getVehicle().getModel();
                }
            });
        }

        return t;
    }

    @Transactional
    public TestBench createTestBench(TestBench testBench) {
        logService.save(new Log("TestBenchService.class",
                "Added TestBench at " + testBench.getLocation(), LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));


        return testBenchRepository.save(testBench);
    }
    @Transactional
    public void deleteTestBenchById(int id) {
        logService.save(new Log("TestBenchService.class",
                "Deleted TestBench at " + getTestBenchById(id).getLocation(), LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));

        testBenchRepository.deleteTestBenchById(id);
    }

    @Transactional
    public TestBench getTestBenchByLocation(String location) {
        return testBenchRepository.findTestBenchByLocation(location);
    }

    @Transactional
    public void save(TestBench testBench) {
        logService.save(new Log("TestBenchService.class",
                "Updated TestBench at " + testBench.getLocation(), LocalDateTime.now(),
                LogSeverity.INFO, LogType.INFO,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));


        testBenchRepository.save(testBench);
    }

    @Transactional
    public List<TestBench> findTestBenchByEverything(Integer id, String location, Status status,
                                                     Integer userId, Integer testId){
        List<TestBench> testBenches = testBenchRepository.findTestBenchesByFilters(id, location, status,
                userId, testId);

        testBenches.forEach( t -> {
            t.getTest().size();
            if (t.getUser() != null) {
                t.getUser().getName();
            }
            if (t.getTest() != null) {
                t.getTest().forEach(te -> {
                    te.getId();
                    if (te.getUserVehicle() != null) {
                        te.getUserVehicle().getId();
                        te.getUserVehicle().getVehicle().getModel();
                    }
                });
            }
        });

        if(testBenches.isEmpty()){
            logger.error("No Test Benches found");
        }

        return testBenches;
    }

    public List<TestBench> getTestBenchesByUserId(int id ) {
        return testBenchRepository.findTestBenchByUser_Id(id);
    }

    @Transactional
    public List<TestBench> findAllByUserEmpty(){
        List<TestBench> testBenches = testBenchRepository.findAllByUserIsNull();

        testBenches.forEach( t -> {
            t.getTest().size();
            if (t.getUser() != null) {
                t.getUser().getName();
            }
            if (t.getTest() != null) {
                t.getTest().forEach(te -> {
                    te.getId();
                    if (te.getUserVehicle() != null) {
                        te.getUserVehicle().getId();
                        te.getUserVehicle().getVehicle().getModel();
                    }
                });
            }
        });

        return testBenches;
    }

}

