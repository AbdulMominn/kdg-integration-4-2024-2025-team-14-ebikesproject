package be.kdg.integration4.evalebike.domain;

public enum VehicleType {
    EBIKE("EBIKE"),
    SCOOTER("SCOOTER"),;
    private final String name;
    VehicleType(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
