package be.kdg.integration4.evalebike.presentation.controller.converter;

import be.kdg.integration4.evalebike.domain.TestType;
import org.springframework.core.convert.converter.Converter;

public class StringToTestTypeConverter implements Converter<String, TestType> {

    @Override
    public TestType convert(String source) {
        return switch (source.toUpperCase().trim()){
            case "STRESS" -> TestType.STRESS;
            case "EFFICIENCY" -> TestType.EFFICIENCY;
            default -> throw new IllegalArgumentException("Invalid test type: " + source);
        };
    }
}
