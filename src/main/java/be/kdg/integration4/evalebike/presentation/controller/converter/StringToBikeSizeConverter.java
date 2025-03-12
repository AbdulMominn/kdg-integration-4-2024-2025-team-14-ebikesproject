package be.kdg.integration4.evalebike.presentation.controller.converter;

import be.kdg.integration4.evalebike.domain.BikeSize;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToBikeSizeConverter implements Converter<String, BikeSize> {
    @Override
    public BikeSize convert(String source) {
        return switch (source.substring(0, Math.min(source.length(), 1)).toUpperCase()) {
            case "S" -> BikeSize.SMALL;
            case "M" -> BikeSize.MEDIUM;
            case "L" -> BikeSize.LARGE;
            default -> throw new IllegalArgumentException("Invalid bike size: " + source);
        };
    }
}
