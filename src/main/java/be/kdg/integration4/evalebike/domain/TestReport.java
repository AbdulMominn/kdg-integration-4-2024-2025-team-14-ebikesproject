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
        private double  batteryVoltage;
        private int batteryCurrent;
        private double batteryCapacity;
        private double batteryTemperatureCelsius;
        private int chargeStatus;
        private int assistanceLevel;
        private double torqueCrankNm;
        private double bikeWheelSpeedKmh;
        private int cadanceRpm;
        private int engineRpm;
        private double enginePowerWatt;
        private double wheelPowerWatt;
        private double rollTorque;
        private double loadcellN;
        private double rolHz;
        private double horizontalInclination;
        private double verticalInclination;
        private int loadPower;
        private Boolean statusPlug;

        @OneToOne
        @JoinColumn(name = "test_id", referencedColumnName = "test_id")
        private Test test;

        public TestReport() {
        }

        public TestReport(int id, Timestamp timestamp, double batteryVoltage, int batteryCurrent, double batteryCapacity, double batteryTemperatureCelsius, int chargeStatus, int assistanceLevel, double torqueCrankNm, double bikeWheelSpeedKmh, int cadanceRpm, int engineRpm, double enginePowerWatt, double wheelPowerWatt, double rollTorque, double loadcellN, double rolHz, double horizontalInclination, double verticalInclination, int loadPower, Boolean statusPlug, Test test) {
            this.id = id;
            this.timestamp = timestamp;
            this.batteryVoltage = batteryVoltage;
            this.batteryCurrent = batteryCurrent;
            this.batteryCapacity = batteryCapacity;
            this.batteryTemperatureCelsius = batteryTemperatureCelsius;
            this.chargeStatus = chargeStatus;
            this.assistanceLevel = assistanceLevel;
            this.torqueCrankNm = torqueCrankNm;
            this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
            this.cadanceRpm = cadanceRpm;
            this.engineRpm = engineRpm;
            this.enginePowerWatt = enginePowerWatt;
            this.wheelPowerWatt = wheelPowerWatt;
            this.rollTorque = rollTorque;
            this.loadcellN = loadcellN;
            this.rolHz = rolHz;
            this.horizontalInclination = horizontalInclination;
            this.verticalInclination = verticalInclination;
            this.loadPower = loadPower;
            this.statusPlug = statusPlug;
            this.test = test;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public Timestamp getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(Timestamp timestamp) {
            this.timestamp = timestamp;
        }

        public double getBatteryVoltage() {
            return batteryVoltage;
        }

        public void setBatteryVoltage(double batteryVoltage) {
            this.batteryVoltage = batteryVoltage;
        }

        public int getBatteryCurrent() {
            return batteryCurrent;
        }

        public void setBatteryCurrent(int batteryCurrent) {
            this.batteryCurrent = batteryCurrent;
        }

        public double getBatteryCapacity() {
            return batteryCapacity;
        }

        public void setBatteryCapacity(double batteryCapacity) {
            this.batteryCapacity = batteryCapacity;
        }

        public double getBatteryTemperatureCelsius() {
            return batteryTemperatureCelsius;
        }

        public void setBatteryTemperatureCelsius(double batteryTemperatureCelsius) {
            this.batteryTemperatureCelsius = batteryTemperatureCelsius;
        }

        public int getChargeStatus() {
            return chargeStatus;
        }

        public void setChargeStatus(int chargeStatus) {
            this.chargeStatus = chargeStatus;
        }

        public int getAssistanceLevel() {
            return assistanceLevel;
        }

        public void setAssistanceLevel(int assistanceLevel) {
            this.assistanceLevel = assistanceLevel;
        }

        public double getTorqueCrankNm() {
            return torqueCrankNm;
        }

        public void setTorqueCrankNm(double torqueCrankNm) {
            this.torqueCrankNm = torqueCrankNm;
        }

        public double getBikeWheelSpeedKmh() {
            return bikeWheelSpeedKmh;
        }

        public void setBikeWheelSpeedKmh(double bikeWheelSpeedKmh) {
            this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
        }

        public int getCadanceRpm() {
            return cadanceRpm;
        }

        public void setCadanceRpm(int cadanceRpm) {
            this.cadanceRpm = cadanceRpm;
        }

        public int getEngineRpm() {
            return engineRpm;
        }

        public void setEngineRpm(int engineRpm) {
            this.engineRpm = engineRpm;
        }

        public double getEnginePowerWatt() {
            return enginePowerWatt;
        }

        public void setEnginePowerWatt(double enginePowerWatt) {
            this.enginePowerWatt = enginePowerWatt;
        }

        public double getWheelPowerWatt() {
            return wheelPowerWatt;
        }

        public void setWheelPowerWatt(double wheelPowerWatt) {
            this.wheelPowerWatt = wheelPowerWatt;
        }

        public double getRollTorque() {
            return rollTorque;
        }

        public void setRollTorque(double rollTorque) {
            this.rollTorque = rollTorque;
        }

        public double getLoadcellN() {
            return loadcellN;
        }

        public void setLoadcellN(double loadcellN) {
            this.loadcellN = loadcellN;
        }

        public double getRolHz() {
            return rolHz;
        }

        public void setRolHz(double rolHz) {
            this.rolHz = rolHz;
        }

        public double getHorizontalInclination() {
            return horizontalInclination;
        }

        public void setHorizontalInclination(double horizontalInclination) {
            this.horizontalInclination = horizontalInclination;
        }

        public double getVerticalInclination() {
            return verticalInclination;
        }

        public void setVerticalInclination(double verticalInclination) {
            this.verticalInclination = verticalInclination;
        }

        public int getLoadPower() {
            return loadPower;
        }

        public void setLoadPower(int loadPower) {
            this.loadPower = loadPower;
        }

        public Boolean getStatusPlug() {
            return statusPlug;
        }

        public void setStatusPlug(Boolean statusPlug) {
            this.statusPlug = statusPlug;
        }

        public Test getTest() {
            return test;
        }

        public void setTest(Test test) {
            this.test = test;
        }

        @Override
        public String toString() {
            return "TestReport{" +
                    "id=" + id +
                    ", timestamp=" + timestamp +
                    ", batteryVoltage=" + batteryVoltage +
                    ", batteryCurrent=" + batteryCurrent +
                    ", batteryCapacity=" + batteryCapacity +
                    ", batteryTemperatureCelsius=" + batteryTemperatureCelsius +
                    ", chargeStatus=" + chargeStatus +
                    ", assisstanceLevel=" + assistanceLevel +
                    ", torqueCrankNm=" + torqueCrankNm +
                    ", bikeWheelSpeedKmh=" + bikeWheelSpeedKmh +
                    ", cadanceRpm=" + cadanceRpm +
                    ", engineRpm=" + engineRpm +
                    ", enginePowerWatt=" + enginePowerWatt +
                    ", wheelPowerWatt=" + wheelPowerWatt +
                    ", rollTorque=" + rollTorque +
                    ", loadcellN=" + loadcellN +
                    ", rolHz=" + rolHz +
                    ", horizontalInclination=" + horizontalInclination +
                    ", verticalInclination=" + verticalInclination +
                    ", loadPower=" + loadPower +
                    ", statusPlug=" + statusPlug +
                    ", test=" + test +
                    '}';
        }
    }
