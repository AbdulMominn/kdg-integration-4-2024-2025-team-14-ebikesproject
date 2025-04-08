package be.kdg.integration4.evalebike.presentation.controller.converter;

import be.kdg.integration4.evalebike.domain.Status;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringtoStatusConverter  implements Converter<String, Status> {

    @Override
    public Status convert(String source) {
        return switch (source.toUpperCase().trim()) {
            case "STARTED" -> Status.STARTED;
            case "PENDING" -> Status.PENDING;
            case "IN_PROGRESS" -> Status.IN_PROGRESS;
            case "FAILED" -> Status.FAILED;
            case "COMPLETED" -> Status.COMPLETED;
            default -> throw new IllegalArgumentException("Invalid status: " + source);

        };
    }
}
