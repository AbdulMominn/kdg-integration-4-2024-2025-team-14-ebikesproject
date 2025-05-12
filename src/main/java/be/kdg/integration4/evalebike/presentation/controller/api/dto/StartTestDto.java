package be.kdg.integration4.evalebike.presentation.controller.api.dto;


public record StartTestDto(
        String type,
        int batteryCapacity,
        int maxSupport,
        double enginePowerMax,
        int enginePowerNominal,
        int engineTorque
) {}
