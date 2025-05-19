package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.repository.TestReportRepository;
import org.springframework.stereotype.Service;

@Service
public class GraphService {
    private final TestReportRepository testReportRepository;
    private final TestReportService testReportService;

    public GraphService(TestReportRepository testReportRepository, TestReportService testReportService) {
        this.testReportRepository = testReportRepository;
        this.testReportService = testReportService;
    }
}
