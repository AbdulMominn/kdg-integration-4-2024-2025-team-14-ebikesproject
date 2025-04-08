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
    private Integer id;

    private String  externalTestId;
    private Timestamp startTimestamp;
    private Timestamp endTimestamp;
    private double batteryVoltage;
    private Integer batteryCurrent;
    private double batteryCapacity;
    private double batteryTemperatureCelsius;
    private double chargeStatus;
    private double assistanceLevel;
    private double torqueCrankNm;
    private double bikeWheelSpeedKmh;
    private Integer cadanceRpm;
    private Integer engineRpm;
    private double enginePowerWatt;
    private double  wheelPowerWattt;
    private double rollTorque;
    private double loadcellN;
    private double rollHz;
    private double horizontalInclination;
    private double verticlalInclination;
    private Integer loadPower;

    @Enumerated(EnumType.STRING)
    private TestType testType;

    @Enumerated(EnumType.STRING)
    private Status status;



//    private String statusPlug;
    @Column(name = "statusPlug")
    private Boolean statusPlug;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "testbench_id", nullable = false)
    private TestBench testbench;

    public Test() {
    }

    public Test(Integer id, Timestamp startTimestamp,Timestamp endTimestamp,double batteryVoltage, Integer batteryCurrent, double batteryCapacity, double batteryTemperatureCelsius, double chargeStatus, double assistanceLevel, double torqueCrankNm, double bikeWheelSpeedKmh, Integer cadanceRpm, Integer engineRpm, double enginePowerWatt, double wheelPowerWattt, double rollTorque, double loadcellN, double rollHz, double horizontalInclination, double verticlalInclination, Integer loadPower, Boolean statusPlug, TestBench testbench, TestType testType, Status status, String externalTestId) {
        this.id = id;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
        this.batteryVoltage = batteryVoltage;
        this.batteryCurrent = batteryCurrent;
        this.batteryCapacity = batteryCapacity;
        this.batteryTemperatureCelsius = batteryTemperatureCelsius;
        this.chargeStatus = chargeStatus;
        this.assistanceLevel = assistanceLevel;
        this.torqueCrankNm = torqueCrankNm;
        this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
        this.cadanceRpm = cadanceRpm;
        this.engineRpm = engineRpm;
        this.enginePowerWatt = enginePowerWatt;
        this.wheelPowerWattt = wheelPowerWattt;
        this.rollTorque = rollTorque;
        this.loadcellN = loadcellN;
        this.rollHz = rollHz;
        this.horizontalInclination = horizontalInclination;
        this.verticlalInclination = verticlalInclination;
        this.loadPower = loadPower;
        this.statusPlug = statusPlug;
        this.testbench = testbench;
        this.testType=testType;
        this.status=status;
        this.externalTestId=externalTestId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public double getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(double batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public Integer getBatteryCurrent() {
        return batteryCurrent;
    }

    public void setBatteryCurrent(Integer batteryCurrent) {
        this.batteryCurrent = batteryCurrent;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public double getBatteryTemperatureCelsius() {
        return batteryTemperatureCelsius;
    }

    public void setBatteryTemperatureCelsius(double batteryTemperatureCelsius) {
        this.batteryTemperatureCelsius = batteryTemperatureCelsius;
    }

    public double getChargeStatus() {
        return chargeStatus;
    }

    public void setChargeStatus(double chargeStatus) {
        this.chargeStatus = chargeStatus;
    }

    public double getAssistanceLevel() {
        return assistanceLevel;
    }

    public void setAssistanceLevel(double assistanceLevel) {
        this.assistanceLevel = assistanceLevel;
    }

    public double getTorqueCrankNm() {
        return torqueCrankNm;
    }

    public void setTorqueCrankNm(double torqueCrankNm) {
        this.torqueCrankNm = torqueCrankNm;
    }

    public double getBikeWheelSpeedKmh() {
        return bikeWheelSpeedKmh;
    }

    public void setBikeWheelSpeedKmh(double bikeWheelSpeedKmh) {
        this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
    }

    public Integer getCadanceRpm() {
        return cadanceRpm;
    }

    public void setCadanceRpm(Integer cadanceRpm) {
        this.cadanceRpm = cadanceRpm;
    }

    public Integer getEngineRpm() {
        return engineRpm;
    }

    public void setEngineRpm(Integer engineRpm) {
        this.engineRpm = engineRpm;
    }

    public double getEnginePowerWatt() {
        return enginePowerWatt;
    }

    public void setEnginePowerWatt(double enginePowerWatt) {
        this.enginePowerWatt = enginePowerWatt;
    }

    public double getWheelPowerWattt() {
        return wheelPowerWattt;
    }

    public void setWheelPowerWattt(double wheelPowerWattt) {
        this.wheelPowerWattt = wheelPowerWattt;
    }

    public double getRollTorque() {
        return rollTorque;
    }

    public void setRollTorque(double rollTorque) {
        this.rollTorque = rollTorque;
    }

    public double getLoadcellN() {
        return loadcellN;
    }

    public void setLoadcellN(double loadcellN) {
        this.loadcellN = loadcellN;
    }

    public double getRollHz() {
        return rollHz;
    }

    public void setRollHz(double rollHz) {
        this.rollHz = rollHz;
    }

    public double getHorizontalInclination() {
        return horizontalInclination;
    }

    public void setHorizontalInclination(double horizontalInclination) {
        this.horizontalInclination = horizontalInclination;
    }

    public double getVerticlalInclination() {
        return verticlalInclination;
    }

    public void setVerticlalInclination(double verticlalInclination) {
        this.verticlalInclination = verticlalInclination;
    }

    public Integer getLoadPower() {
        return loadPower;
    }

    public void setLoadPower(Integer loadPower) {
        this.loadPower = loadPower;
    }

    public Boolean getStatusPlug() {
        return statusPlug;
    }

    public void setStatusPlug(Boolean statusPlug) {
        this.statusPlug = statusPlug;
    }

    public TestBench getTestbench() {
        return testbench;
    }

    public void setTestbench(TestBench testbench) {
        this.testbench = testbench;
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

    public String getExternalTestId() {
        return externalTestId;
    }

    public void setExternalTestId(String externalTestId) {
        this.externalTestId = externalTestId;
    }
}