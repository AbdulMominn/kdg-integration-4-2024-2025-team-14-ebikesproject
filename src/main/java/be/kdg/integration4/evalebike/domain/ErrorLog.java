package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class ErrorLog {
    @Id
    @GeneratedValue
    private Long id;

    private String source;
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private ErrorSeverity severity;
}
