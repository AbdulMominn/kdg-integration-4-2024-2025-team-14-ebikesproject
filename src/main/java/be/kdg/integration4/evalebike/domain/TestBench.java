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

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;


    public TestBench() {
    }



    //    private User user;
    //test becnch
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }



}
