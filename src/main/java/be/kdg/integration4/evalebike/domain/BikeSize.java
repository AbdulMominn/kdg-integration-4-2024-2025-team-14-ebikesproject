package be.kdg.integration4.evalebike.domain;

public enum BikeSize {
    SMALL("S"),
    MEDIUM("M"),
    LARGE("L");
    private String name;
    BikeSize(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
