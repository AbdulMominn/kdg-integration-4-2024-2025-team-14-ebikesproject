package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "testreport")
public class TestReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "testreport_id")
    private int id;

    public TestReport() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


}
