package be.kdg.integration4.evalebike.presentation.controller.exceptionHandler;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.Log;
import be.kdg.integration4.evalebike.domain.LogSeverity;
import be.kdg.integration4.evalebike.domain.LogType;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.service.LogService;
import be.kdg.integration4.evalebike.service.UserService;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.UUID;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final LogService logService;
    private final UserService userService;

    public GlobalExceptionHandler(LogService logService, UserService userService) {
        this.logService = logService;
        this.userService = userService;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex) {
        LogSeverity severity = determineSeverity(ex);
        logService.save(new Log(
                ex.getStackTrace()[0].getClassName(), ex.getMessage(), LocalDateTime.now(), severity,
                LogType.ERROR,
                userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null
        ));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred.");
    }

    private LogSeverity determineSeverity(Exception ex) {
        if (ex instanceof NullPointerException || ex instanceof IllegalStateException) {
            return LogSeverity.CRITICAL;
        } else if (ex instanceof IOException || ex instanceof SQLException) {
            return LogSeverity.ERROR;
        } else if (ex instanceof IllegalArgumentException || ex instanceof ValidationException) {
            return LogSeverity.WARN;
        } else {
            return LogSeverity.INFO;
        }
    }
}
