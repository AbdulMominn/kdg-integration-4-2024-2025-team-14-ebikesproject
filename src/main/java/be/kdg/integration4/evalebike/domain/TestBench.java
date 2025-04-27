package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "testbenchs")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "testbench_id")
    private int id;

    private String location;
    @Enumerated(EnumType.STRING)
    private Status status;

    @OneToMany(mappedBy = "testbench")
    private List<Test> test = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @OneToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;


    public TestBench() {
    }

    public TestBench(int id, String location, Status status, List<Test> test, User user, Vehicle vehicle) {
        this.id = id;
        this.location = location;
        this.status = status;
        this.test = test;
        this.user = user;
        this.vehicle = vehicle;
    }



    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Test> getTest() {
        return test;
    }

    public void setTest(List<Test> test) {
        this.test = test;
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

    //    private User user;
    //test becnch
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "TestBench{" +
                "id=" + id +
                '}';
    }
}
