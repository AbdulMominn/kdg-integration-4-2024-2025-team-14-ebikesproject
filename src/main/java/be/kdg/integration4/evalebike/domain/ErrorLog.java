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

    public ErrorLog() {
    }

    public ErrorLog(String source, String errorCode, String message, LocalDateTime timestamp, ErrorSeverity severity) {
        this.source = source;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = timestamp;
        this.severity = severity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public ErrorSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(ErrorSeverity severity) {
        this.severity = severity;
    }
}
