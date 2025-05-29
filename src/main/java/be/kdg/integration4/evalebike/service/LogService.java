package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Log;
import be.kdg.integration4.evalebike.domain.LogSeverity;
import be.kdg.integration4.evalebike.domain.LogType;
import be.kdg.integration4.evalebike.repository.LogRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LogService {
    private static final Logger logger = LoggerFactory.getLogger(LogService.class);

    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @Transactional
    public void deleteAll() {
        logger.info("Deleting all logs");
        logRepository.deleteAll();
    }

    @Transactional
    public void deleteById(long id) {
        logger.info("Deleting log with id: " + id);
        logRepository.deleteById(id);
    }

    @Transactional
    public Optional<Log> getLogById(long id) {
        logger.info("Getting log with id: " + id);
        return logRepository.findById(id);
    }

    @Transactional
    public List<Log> getAllLogs() {
        logger.info("Getting all logs");
        return logRepository.findAllByOrderByTimestampDesc();
    }

    @Transactional
    public Log save(Log log) {
        logger.info("Saving log: " + log);
        return logRepository.save(log);
    }

    @Transactional
    public List<Log> getBySeverity(List<LogSeverity> severities){
        logger.info("Finding logs with severity in: " + severities);
        return logRepository.findBySeverityInOrderByTimestampDesc(severities);
    }

    @Transactional
    public List<Log> getByTimestamp(LocalDateTime timestamp){
        logger.info("Finding logs with timestamp");
        return logRepository.findByTimestamp(timestamp);
    }

    @Transactional
    public List<Log> getByType(List<LogType> types){
        logger.info("Finding logs with type in: " + types);
        return logRepository.findByTypeInOrderByTimestampDesc(types);
    }
}
