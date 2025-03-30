package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private int id;

    private String brand;
    private String model;
    private String ChassisNumber;
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    private String motorType;
    private int batteryCapacity;
    private int maxSupport;
    private int enginePowerMax;
    private int enginePowerNominal;
    private int engineTorque;

    @OneToOne(mappedBy = "vehicle")
    private TestBench testBench;

    @OneToMany(mappedBy = "vehicle",orphanRemoval = true, fetch = FetchType.LAZY)
    private List<UserVehicle> userVehicles= new ArrayList<UserVehicle>();

    public Vehicle() {
    }

    public Vehicle(int id, String brand, String model, String chassisNumber, VehicleType vehicleType, String motorType, TestBench testBench, List<UserVehicle> userVehicles,
                   int batteryCapacity) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        ChassisNumber = chassisNumber;
        this.vehicleType = vehicleType;
        this.motorType = motorType;
        this.testBench = testBench;
        this.userVehicles = userVehicles;
        this.batteryCapacity = batteryCapacity;
    }

    public TestBench getTestBench() {
        return testBench;
    }

    public void setTestBench(TestBench testBench) {
        this.testBench = testBench;
    }

    public List<UserVehicle> getUserVehicles() {
        return userVehicles;
    }

    public void setUserVehicles(List<UserVehicle> userVehicles) {
        this.userVehicles = userVehicles;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getChassisNumber() {
        return ChassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        ChassisNumber = chassisNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getMotorType() {
        return motorType;
    }

    public void setMotorType(String motorType) {
        this.motorType = motorType;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getMaxSupport() {
        return maxSupport;
    }

    public void setMaxSupport(int maxSupport) {
        this.maxSupport = maxSupport;
    }

    public int getEnginePowerMax() {
        return enginePowerMax;
    }

    public void setEnginePowerMax(int enginePowerMax) {
        this.enginePowerMax = enginePowerMax;
    }

    public int getEnginePowerNominal() {
        return enginePowerNominal;
    }

    public void setEnginePowerNominal(int enginePowerNominal) {
        this.enginePowerNominal = enginePowerNominal;
    }

    public int getEngineTorque() {
        return engineTorque;
    }

    public void setEngineTorque(int engineTorque) {
        this.engineTorque = engineTorque;
    }
}
