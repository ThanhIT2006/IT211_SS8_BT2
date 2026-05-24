package re.bt2.aspect;

import java.util.Locale;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class DataSanitizationAspect {
    @Around("execution(* re.bt2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if (args.length > 1 && args[1] instanceof String passengerName) {
            args[1] = passengerName.trim().toUpperCase(Locale.ROOT);
        }
        return joinPoint.proceed(args);
    }
}
