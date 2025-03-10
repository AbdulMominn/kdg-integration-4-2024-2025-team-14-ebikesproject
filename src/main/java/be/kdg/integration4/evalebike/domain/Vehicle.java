package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    //attribute
    private String brand;
    private String model;
    private String ChassisNumber;
    private LocalDate date;
    private VehicleType vehicleType;

}
