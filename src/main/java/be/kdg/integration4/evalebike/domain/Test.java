package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

import java.sql.Timestamp;
import be.kdg.integration4.evalebike.domain.TestBench;

@Entity
@Table(name = "tests")
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "test_id")
    private int id;
    private double batteryVoltage;
    private double batteryCurrent;
    private double batteryCapacity;
    private double batteryTemperature;
    private double bikeWheelSpeed;
    private double enginePower;
    private double rollTorque;
    private int loadPower;
    private Timestamp timestamp;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "testbench_id", nullable = false)
    private TestBench testbench; // Ensure this field exists in `Test`


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(double batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public double getBatteryCurrent() {
        return batteryCurrent;
    }

    public void setBatteryCurrent(double batteryCurrent) {
        this.batteryCurrent = batteryCurrent;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public double getBatteryTemperature() {
        return batteryTemperature;
    }

    public void setBatteryTemperature(double batteryTemperature) {
        this.batteryTemperature = batteryTemperature;
    }

    public double getBikeWheelSpeed() {
        return bikeWheelSpeed;
    }

    public void setBikeWheelSpeed(double bikeWheelSpeed) {
        this.bikeWheelSpeed = bikeWheelSpeed;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(double enginePower) {
        this.enginePower = enginePower;
    }

    public double getRollTorque() {
        return rollTorque;
    }

    public void setRollTorque(double rollTorque) {
        this.rollTorque = rollTorque;
    }

    public int getLoadPower() {
        return loadPower;
    }

    public void setLoadPower(int loadPower) {
        this.loadPower = loadPower;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}
