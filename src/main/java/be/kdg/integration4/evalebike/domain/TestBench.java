package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;
import org.springframework.stereotype.Component;

@Entity
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TestBench")
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
