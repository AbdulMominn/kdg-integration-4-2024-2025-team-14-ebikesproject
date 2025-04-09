package be.kdg.integration4.evalebike.domain;

public enum BikeSize {
    SMALL("Small"),
    MEDIUM("Medium"),
    LARGE("Large");
    private String name;
    BikeSize(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
