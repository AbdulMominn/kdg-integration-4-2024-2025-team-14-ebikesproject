package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "testdata")
public class TestData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "testdata_id")
    private int id;
    private double batteryVoltage;
    private double batteryCurrent;
    private double batteryCapacity;
    private double batteryTemperature;
    private double bikeWheelSpeed;
    private double enginePower;
    private double rollTorque;
    private int loadPower;

    public TestData() {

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

