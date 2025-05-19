package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.ErrorLog;
import be.kdg.integration4.evalebike.domain.ErrorSeverity;
import be.kdg.integration4.evalebike.repository.ErrorLogRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ErrorLogService {
    private static final Logger logger = LoggerFactory.getLogger(ErrorLogService.class);

    private final ErrorLogRepository errorLogRepository;

    public ErrorLogService(ErrorLogRepository errorLogRepository) {
        this.errorLogRepository = errorLogRepository;
    }

    @Transactional
    public void delete(long id) {
        errorLogRepository.deleteById(id);
        logger.info("Deleted an error log");
    }

    @Transactional
    public void deleteAll() {
        errorLogRepository.deleteAll();
        logger.info("Deleted all error logs");
    }

    @Transactional
    public ErrorLog getErrorLogById(long id) {
        logger.info("Getting error log with id: " + id);
        return errorLogRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Error Log not found"));
    }

    @Transactional
    public List<ErrorLog> getAllErrorLogs() {
        logger.info("Getting all error logs");
        return errorLogRepository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    }

    @Transactional
    public ErrorLog save(ErrorLog errorLog) {
        logger.info("Saving error log: " + errorLog);
        return errorLogRepository.save(errorLog);
    }

    @Transactional
    public List<ErrorLog> findBySeverityIn(List<ErrorSeverity> severities){
        logger.info("Finding error logs with severity in: " + severities);
        return errorLogRepository.findBySeverityInOrderByTimestampDesc(severities);
    }
}
