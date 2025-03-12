package be.kdg.integration4.evalebike.presentation.controller.converter;

import be.kdg.integration4.evalebike.domain.VehicleType;
import org.springframework.core.convert.converter.Converter;

public class StringtoVehicleTypeConverter implements Converter<String, VehicleType> {

    @Override
    public VehicleType convert(String source) {
        return switch (source.toUpperCase().trim()) {
            case "EBIKE" -> VehicleType.EBIKE;
            case "SCOOTER" -> VehicleType.SCOOTER;
            default -> throw new IllegalArgumentException("Invalid vehicle type: " + source);
        };
    }
}
