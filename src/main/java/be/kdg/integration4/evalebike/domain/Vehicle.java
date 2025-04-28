package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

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
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    private String motorType;
    @Enumerated(EnumType.STRING)
    private BikeSize bikeSize;
    private String gearType;
    private int batteryCapacity;
    private int maxSupport;
    private int enginePowerMax;
    private int enginePowerNominal;
    private int engineTorque;
    private int productionYear;

    @OneToOne(mappedBy = "vehicle")
    private TestBench testBench;

    @OneToMany(mappedBy = "vehicle",orphanRemoval = true, fetch = FetchType.LAZY)
    private List<UserVehicle> userVehicles= new ArrayList<UserVehicle>();

    public Vehicle() {
    }

    public Vehicle(int id, String brand, String model, VehicleType vehicleType, String motorType, BikeSize bikeSize, String gearType, int batteryCapacity, int maxSupport, int enginePowerMax, int enginePowerNominal, int engineTorque, int productionYear, TestBench testBench) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
        this.motorType = motorType;
        this.bikeSize = bikeSize;
        this.gearType = gearType;
        this.batteryCapacity = batteryCapacity;
        this.maxSupport = maxSupport;
        this.enginePowerMax = enginePowerMax;
        this.enginePowerNominal = enginePowerNominal;
        this.engineTorque = engineTorque;
        this.productionYear = productionYear;
        this.testBench = testBench;
    }

    public BikeSize getBikeSize() {
        return bikeSize;
    }

    public void setBikeSize(BikeSize bikeSize) {
        this.bikeSize = bikeSize;
    }
    public String getGearType() {
        return gearType;
    }

    public void setGearType(String gearType) {
        this.gearType = gearType;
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

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", vehicleType=" + vehicleType +
                ", motorType='" + motorType + '\'' +
                ", bikeSize=" + bikeSize +
                ", gearType='" + gearType + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", maxSupport=" + maxSupport +
                ", enginePowerMax=" + enginePowerMax +
                ", enginePowerNominal=" + enginePowerNominal +
                ", engineTorque=" + engineTorque +
                ", productionYear=" + productionYear +
                ", testBench=" + testBench +
                '}';
    }
}
