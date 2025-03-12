package be.kdg.integration4.evalebike.presentation.controller.converter;

import be.kdg.integration4.evalebike.domain.Roles;
import org.springframework.core.convert.converter.Converter;

public class StringtoRolesConverter implements Converter<String, Roles> {

    @Override
    public Roles convert(String source) {
        return switch (source.toUpperCase().trim()) {
            case "SUPERADMIN" -> Roles.SUPERADMIN;
            case "CUSTOMER" -> Roles.CUSTOMER;
            case "ADMINISTRATOR" -> Roles.ADMINISTRATOR;
            case "TECHNICIAN" -> Roles.TECHNICIAN;
            default -> throw new IllegalArgumentException("Invalid role: " + source);
        };

    }
}
