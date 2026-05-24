package re.bt2.aspect;

import re.bt2.repository.TicketRepository;
import java.util.Optional;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class CancellationPolicyAspect {
    private final TicketRepository ticketRepository;
    public CancellationPolicyAspect(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }
    @Before("execution(* com.ex02.service.TicketService.cancelTicket(..)) && args(ticketId)")
    public void preventLateCancellation(Long ticketId) {
        Optional<Long> hoursUntilDeparture = ticketRepository.findHoursUntilDepartureByTicketId(ticketId);
        if (hoursUntilDeparture.isPresent() && hoursUntilDeparture.get() < 24) {
            throw new RuntimeException("Cannot cancel ticket less than 24 hours before departure");
        }
    }
}