package re.bt2.service;

import re.bt2.entity.Flight;
import re.bt2.entity.Ticket;
import re.bt2.repository.FlightRepository;
import re.bt2.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    public static final String STATUS_BOOKED = "BOOKED";
    public static final String STATUS_CANCELED = "CANCELED";

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public TicketService(FlightRepository flightRepository, TicketRepository ticketRepository) {
        this.flightRepository = flightRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public Ticket bookTicket(String flightNumber, String passengerName) {
        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightNumber));

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats for flight: " + flightNumber);
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Ticket ticket = new Ticket();
        ticket.setPassengerName(passengerName);
        ticket.setFlightId(flight.getId());
        ticket.setStatus(STATUS_BOOKED);
        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found: " + ticketId));

        if (STATUS_CANCELED.equals(ticket.getStatus())) {
            throw new RuntimeException("Ticket already canceled: " + ticketId);
        }

        Flight flight = flightRepository.findById(ticket.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found for ticket: " + ticketId));

        ticket.setStatus(STATUS_CANCELED);
        flight.setAvailableSeats(flight.getAvailableSeats() + 1);

        flightRepository.save(flight);
        return ticketRepository.save(ticket);
    }
}