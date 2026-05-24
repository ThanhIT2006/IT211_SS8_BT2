package re.bt2.repository;

import re.bt2.entity.Ticket;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Query("""
            select timestampdiff(HOUR, current_timestamp, f.departureTime)
            from Ticket t
            join Flight f on f.id = t.flightId
            where t.id = :ticketId
            """)
    Optional<Long> findHoursUntilDepartureByTicketId(@Param("ticketId") Long ticketId);
}