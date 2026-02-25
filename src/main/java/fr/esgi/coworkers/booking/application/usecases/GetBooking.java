package fr.esgi.coworkers.booking.application.usecases;

import fr.esgi.coworkers.booking.domain.Booking;

public interface GetBooking {
    Booking handle(Long id);
}
