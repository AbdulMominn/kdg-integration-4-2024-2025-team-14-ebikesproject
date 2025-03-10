package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "testbench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "testbench_id")
    private int id;

    private String location;
    private Status status;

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
