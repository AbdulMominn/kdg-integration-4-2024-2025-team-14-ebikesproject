package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.Entity;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Alert {

    private  String message;
    private  LocalDateTime time;
    private SensorReading sensorReading;
    private User user;

    public Alert() {
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public SensorReading getSensorReading() {
        return sensorReading;
    }

    public void setSensorReading(SensorReading sensorReading) {
        this.sensorReading = sensorReading;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
