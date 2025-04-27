package be.kdg.integration4.evalebike.presentation.controller.api.dtos;

public class BikeDTO {
    private int id;
    private String brand;
    private double batteryCapacity;
    private double maxSupport;
    private double enginePowerMax;
    private double enginePowerNominal;
    private double engineTorque;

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

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public double getMaxSupport() {
        return maxSupport;
    }

    public void setMaxSupport(double maxSupport) {
        this.maxSupport = maxSupport;
    }

    public double getEnginePowerMax() {
        return enginePowerMax;
    }

    public void setEnginePowerMax(double enginePowerMax) {
        this.enginePowerMax = enginePowerMax;
    }

    public double getEnginePowerNominal() {
        return enginePowerNominal;
    }

    public void setEnginePowerNominal(double enginePowerNominal) {
        this.enginePowerNominal = enginePowerNominal;
    }

    public double getEngineTorque() {
        return engineTorque;
    }

    public void setEngineTorque(double engineTorque) {
        this.engineTorque = engineTorque;
    }
}
