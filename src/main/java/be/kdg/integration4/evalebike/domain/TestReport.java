    package be.kdg.integration4.evalebike.domain;

    import jakarta.persistence.*;

    import java.sql.Timestamp;

    @Entity
    @Table(name = "testreports")
    public class TestReport {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "testreport_id")
        private int id;
        private Timestamp timestamp;

        public TestReport() {
        }



        public TestReport(int id, Timestamp timestamp) {
            this.id = id;
            this.timestamp = timestamp;
        }

        public Timestamp getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(Timestamp timestamp) {
            this.timestamp = timestamp;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }


    }
