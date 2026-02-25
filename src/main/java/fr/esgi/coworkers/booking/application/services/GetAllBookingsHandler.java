package fr.esgi.coworkers.booking.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.booking.application.usecases.GetAllBookings;
import fr.esgi.coworkers.booking.domain.Booking;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
class GetAllBookingsHandler implements GetAllBookings {
    private static final ZoneId ZONE = ZoneId.of("Europe/Paris");

    private final BookingRepository bookingRepository;

    GetAllBookingsHandler(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> handle(Long roomId, LocalDateTime from, LocalDateTime to) {
        Instant fromInstant = from != null ? from.atZone(ZONE).toInstant() : null;
        Instant toInstant = to != null ? to.atZone(ZONE).toInstant() : null;
        return bookingRepository.findAllFiltered(roomId, fromInstant, toInstant);
    }
}
