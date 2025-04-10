package be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel;

import be.kdg.integration4.evalebike.domain.TestType;
import jakarta.validation.constraints.NotNull;

public class TestActivationViewModel {

    @NotNull
    private int customerId;
    @NotNull
    private int bikeId;
    @NotNull
    private TestType testType;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getBikeId() {
        return bikeId;
    }

    public void setBikeId(int bikeId) {
        this.bikeId = bikeId;
    }

    public TestType getTestType() {
        return testType;
    }

    public void setTestType(TestType testType) {
        this.testType = testType;
    }
}
