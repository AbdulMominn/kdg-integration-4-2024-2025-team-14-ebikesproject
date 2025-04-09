package be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel;


import be.kdg.integration4.evalebike.domain.BikeSize;
import be.kdg.integration4.evalebike.domain.VehicleType;
import jakarta.validation.constraints.*;

public class BikeViewModel {
    @NotBlank(message = "Brand is required")
    private String eBikeBrand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotBlank(message = "Chassis Number is required")
    private String chassisNumber;

    @Min(value = 2000, message = "Production year must be after 2000")
    @Max(value = 2100, message = "Production year must be before 2100")
    private int productionYear;

    @NotNull(message = "Vehicle Type is required")
    private VehicleType vehicleType;

    @NotBlank(message = "Motor Type is required")
    private String motorType;

    @NotNull(message = "Bike Size is required")
    private BikeSize bikeSize;

    @Min(value = 0, message = "Mileage must be non-negative")
    private int mileage;

    @NotBlank(message = "Gear Type is required")
    private String gearType;

    @Min(value = 0, message = "Battery capacity must be non-negative")
    private int batteryCapacity;
    private int maxSupport;
    private int engineMaxPower;
    private int enginePowerNominal;
    private int engineTorque;

    @NotNull(message = "Customer is required")
    private int customerId;


    // Getters and Setters


    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String geteBikeBrand() {
        return eBikeBrand;
    }

    public void seteBikeBrand(String eBikeBrand) {
        this.eBikeBrand = eBikeBrand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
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

    public BikeSize getBikeSize() {
        return bikeSize;
    }

    public void setBikeSize(BikeSize bikeSize) {
        this.bikeSize = bikeSize;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getGearType() {
        return gearType;
    }

    public void setGearType(String gearType) {
        this.gearType = gearType;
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

    public int getEngineMaxPower() {
        return engineMaxPower;
    }

    public void setEngineMaxPower(int engineMaxPower) {
        this.engineMaxPower = engineMaxPower;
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
