package be.kdg.integration4.evalebike.presentation.controller.exceptionHandler;

import be.kdg.integration4.evalebike.domain.ErrorLog;
import be.kdg.integration4.evalebike.domain.ErrorSeverity;
import be.kdg.integration4.evalebike.repository.ErrorLogRepository;
import be.kdg.integration4.evalebike.service.ErrorLogService;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.UUID;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final ErrorLogService errorLogService;

    public GlobalExceptionHandler(ErrorLogService errorLogService) {
        this.errorLogService = errorLogService;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex) {
        ErrorSeverity severity = determineSeverity(ex);
        errorLogService.save(new ErrorLog(
                "Application", "EX-" + UUID.randomUUID(), ex.getMessage(), LocalDateTime.now(), severity
        ));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred.");
    }

    private ErrorSeverity determineSeverity(Exception ex) {
        if (ex instanceof NullPointerException || ex instanceof IllegalStateException) {
            return ErrorSeverity.CRITICAL;
        } else if (ex instanceof IOException || ex instanceof SQLException) {
            return ErrorSeverity.ERROR;
        } else if (ex instanceof IllegalArgumentException || ex instanceof ValidationException) {
            return ErrorSeverity.WARN;
        } else {
            return ErrorSeverity.INFO;
        }
    }
}
