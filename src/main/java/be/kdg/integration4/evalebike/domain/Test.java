package be.kdg.integration4.evalebike.domain;

import be.kdg.integration4.evalebike.presentation.controller.api.dtos.StartTestDto;
import jakarta.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import be.kdg.integration4.evalebike.domain.TestBench;

@Entity
@Table(name = "tests")
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private int id;

    private String  externalTestId;
    private Timestamp startTimestamp;
    private Timestamp endTimestamp;
    @Enumerated(EnumType.STRING)
    private TestType testType;

    @Enumerated(EnumType.STRING)
    private Status status;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "testbench_id", nullable = false)
    private TestBench testbench;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @OneToOne(mappedBy = "test", cascade = CascadeType.ALL)
    private TestReport testReport;


    public Test() {
    }

    public Test(int id, String externalTestId, Timestamp startTimestamp, Timestamp endTimestamp, TestType testType, Status status, TestBench testbench, TestReport testReport) {
        this.id = id;
        this.externalTestId = externalTestId;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
        this.testType = testType;
        this.status = status;
        this.testbench = testbench;
        this.testReport = testReport;
    }

    public TestReport getTestReport() {
        return testReport;
    }

    public void setTestReport(TestReport testReport) {
        this.testReport = testReport;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public TestType getTestType() {
        return testType;
    }

    public void setTestType(TestType testType) {
        this.testType = testType;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getExternalTestId() {
        return externalTestId;
    }

    public void setExternalTestId(String externalTestId) {
        this.externalTestId = externalTestId;
    }

    public Timestamp getStartTimestamp() {
        return startTimestamp;
    }

    public void setStartTimestamp(Timestamp startTimestamp) {
        this.startTimestamp = startTimestamp;
    }

    public Timestamp getEndTimestamp() {
        return endTimestamp;
    }

    public void setEndTimestamp(Timestamp endTimestamp) {
        this.endTimestamp = endTimestamp;
    }

    public TestBench getTestbench() {
        return testbench;
    }

    public void setTestbench(TestBench testbench) {
        this.testbench = testbench;
    }
}