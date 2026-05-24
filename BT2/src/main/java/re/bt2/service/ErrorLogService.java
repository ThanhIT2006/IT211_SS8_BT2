package re.bt2.service;

import re.bt2.entity.ErrorLog;
import re.bt2.repository.ErrorLogRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ErrorLogService {

    private final ErrorLogRepository errorLogRepository;

    public ErrorLogService(ErrorLogRepository errorLogRepository) {
        this.errorLogRepository = errorLogRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void save(String methodName, Throwable exception) {
        ErrorLog errorLog = new ErrorLog();
        errorLog.setTimestamp(LocalDateTime.now());
        errorLog.setMethodName(methodName);
        errorLog.setExceptionMessage(exception.getMessage() != null ? exception.getMessage() : exception.toString());
        errorLogRepository.save(errorLog);
    }
}
