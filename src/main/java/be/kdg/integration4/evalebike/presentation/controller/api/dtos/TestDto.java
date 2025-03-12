package be.kdg.integration4.evalebike.presentation.controller.api.dtos;

import java.time.LocalDateTime;

public record TestDto(
        String id,
        LocalDateTime expiryDate,
        String state,
        String type,
        int batteryCapacity,
        int maxSupport,
        int enginePowerMax,
        int enginePowerNominal,
        int engineTorque
) {}