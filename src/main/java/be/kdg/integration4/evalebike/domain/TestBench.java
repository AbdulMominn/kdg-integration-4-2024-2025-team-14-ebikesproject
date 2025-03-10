package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "testbench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "testbench_id")
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
