package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "systemlog")
public class SystemLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="systemlog_id")
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
