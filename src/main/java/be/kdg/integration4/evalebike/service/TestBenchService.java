package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.TestBench;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.repository.TestBenchRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestBenchService {
    private final TestBenchRepository testBenchRepository;

    public TestBenchService(TestBenchRepository testBenchRepository) {
        this.testBenchRepository = testBenchRepository;
    }

    public List<TestBench> getAllTestBenches() {
        return testBenchRepository.findAll();
    }

    public TestBench getTestBenchById(int id) {
        return testBenchRepository.findTestBenchById(id);
    }

    @Transactional
    public TestBench createTestBench(TestBench testBench) {
        return testBenchRepository.save(testBench);
    }
    @Transactional
    public void deleteTestBenchById(int id) {
        testBenchRepository.deleteTestBenchById(id);
    }

    @Transactional
    public TestBench getTestBenchByLocation(String location) {
        return testBenchRepository.findTestBenchByLocation(location);
    }

    @Transactional
    public List<TestBench> getTestBenchesByOwner(User user) {
        return testBenchRepository.findAllByUser(user);
    }

    @Transactional
    public void save(TestBench testBench) {
        testBenchRepository.save(testBench);
    }



}
