package fr.esgi.coworkers.booking.application.usecases;

import fr.esgi.coworkers.booking.domain.Booking;

import java.time.LocalDateTime;
import java.util.List;

public interface GetAllBookings {
    List<Booking> handle(Long roomId, LocalDateTime from, LocalDateTime to);
}
