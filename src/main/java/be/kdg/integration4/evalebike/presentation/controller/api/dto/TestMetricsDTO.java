    package be.kdg.integration4.evalebike.presentation.controller.api.dto;


    import java.time.LocalDateTime;

    public class TestMetricsDTO {
        private int testId;
        private double maxEnginePower;
        private double enginePowerDeviation;
        private double maxEngineTorque;
        private double engineTorqueDeviation;
        private double maxWheelPower;
        private double maxWheelPowerDeviation;
        private double averageEnginePower;
        private double temperatureRange;
        private int testProcedureOverviewScore;
        private double availableCapacity;
        private double batteryHealth;
        private int batteryHealthScore;
        private LocalDateTime startTimestamp;

        public LocalDateTime getStartTimestamp() {
            return startTimestamp;
        }

        public void setStartTimestamp(LocalDateTime startTimestamp) {
            this.startTimestamp = startTimestamp;
        }

        public int getTestId() {
            return testId;
        }

        public void setTestId(int testId) {
            this.testId = testId;
        }

        public double getMaxEnginePower() {
            return maxEnginePower;
        }

        public void setMaxEnginePower(double maxEnginePower) {
            this.maxEnginePower = maxEnginePower;
        }

        public double getEnginePowerDeviation() {
            return enginePowerDeviation;
        }

        public void setEnginePowerDeviation(double enginePowerDeviation) {
            this.enginePowerDeviation = enginePowerDeviation;
        }

        public double getMaxEngineTorque() {
            return maxEngineTorque;
        }

        public void setMaxEngineTorque(double maxEngineTorque) {
            this.maxEngineTorque = maxEngineTorque;
        }

        public double getEngineTorqueDeviation() {
            return engineTorqueDeviation;
        }

        public void setEngineTorqueDeviation(double engineTorqueDeviation) {
            this.engineTorqueDeviation = engineTorqueDeviation;
        }

        public double getMaxWheelPower() {
            return maxWheelPower;
        }

        public void setMaxWheelPower(double maxWheelPower) {
            this.maxWheelPower = maxWheelPower;
        }

        public double getMaxWheelPowerDeviation() {
            return maxWheelPowerDeviation;
        }

        public void setMaxWheelPowerDeviation(double maxWheelPowerDeviation) {
            this.maxWheelPowerDeviation = maxWheelPowerDeviation;
        }

        public double getAverageEnginePower() {
            return averageEnginePower;
        }

        public void setAverageEnginePower(double averageEnginePower) {
            this.averageEnginePower = averageEnginePower;
        }

        public double getTemperatureRange() {
            return temperatureRange;
        }

        public void setTemperatureRange(double temperatureRange) {
            this.temperatureRange = temperatureRange;
        }

        public int  getTestProcedureOverviewScore() {
            return testProcedureOverviewScore;
        }

        public void setTestProcedureOverviewScore(int   testProcedureOverviewScore) {
            this.testProcedureOverviewScore = testProcedureOverviewScore;
        }

        public double getAvailableCapacity() {
            return availableCapacity;
        }

        public void setAvailableCapacity(double availableCapacity) {
            this.availableCapacity = availableCapacity;
        }

        public double getBatteryHealth() {
            return batteryHealth;
        }

        public void setBatteryHealth(double batteryHealth) {
            this.batteryHealth = batteryHealth;
        }

        public int getBatteryHealthScore() {
            return batteryHealthScore;
        }

        public void setBatteryHealthScore(int batteryHealthScore) {
            this.batteryHealthScore = batteryHealthScore;
        }

    }
