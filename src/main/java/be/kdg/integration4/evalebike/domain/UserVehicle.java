package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Entity
@Table(name = "uservehicles",uniqueConstraints = {@UniqueConstraint(columnNames ={"user_id","vehicle_id"})})
public class UserVehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uservehicle_id")
    private int id;
    private int mileage;
    private int productionYear;
    private String chassisNumber;


    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name="user_id",nullable=false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne(optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name="vehicle_id",nullable=false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Vehicle vehicle;


    public UserVehicle() {
    }

    public UserVehicle(int id, int mileage, int productionYear, String chassisNumber, User user, Vehicle vehicle) {
        this.id = id;
        this.mileage = mileage;
        this.productionYear = productionYear;
        this.chassisNumber = chassisNumber;
        this.user = user;
        this.vehicle = vehicle;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    @Override
    public String toString() {
        return "UserVehicle{" +
                "id=" + id +
                ", mileage=" + mileage +
                ", productionYear=" + productionYear +
                ", chassisNumber='" + chassisNumber + '\'' +
                ", user=" + user +
                ", vehicle=" + vehicle +
                '}';
    }
}
