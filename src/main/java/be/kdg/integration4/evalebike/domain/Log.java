package be.kdg.integration4.evalebike.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.LazyToOne;

import java.time.LocalDateTime;

@Entity
@Table(name = "logs")
public class Log {
    @Id
    @GeneratedValue
    private Long id;

    private String initiatorEmail;

    private String source;
    private String message;
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private LogSeverity severity;
    @Enumerated(EnumType.STRING)
    private LogType type;

    public Log() {
    }

    public Log(String source, String message, LocalDateTime timestamp, LogSeverity severity, LogType type, String initiator) {
        this.source = source;
        this.message = message;
        this.timestamp = timestamp;
        this.severity = severity;
        this.type = type;
        this.initiatorEmail = initiator;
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

    public LogSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(LogSeverity severity) {
        this.severity = severity;
    }

    public LogType getType() {
        return type;
    }

    public void setType(LogType type) {
        this.type = type;
    }

    public String getInitiator() {
        return initiatorEmail;
    }

    public void setInitiator(String initiator) {
        this.initiatorEmail = initiator;
    }
}
