package re.bt2.aspect;

import re.bt2.service.ErrorLogService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
public class ServiceFailureLoggingAspect {
    private final ErrorLogService errorLogService;

    public ServiceFailureLoggingAspect(ErrorLogService errorLogService) {
        this.errorLogService = errorLogService;
    }

    @AfterThrowing(
            pointcut = "execution(* re.bt2.service.TicketService.*(..))",
            throwing = "exception"
    )
    public void logServiceFailure(JoinPoint joinPoint, Throwable exception) {
        errorLogService.save(joinPoint.getSignature().toShortString(), exception);
    }
}