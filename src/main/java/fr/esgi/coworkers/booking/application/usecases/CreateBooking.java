package fr.esgi.coworkers.booking.application.usecases;

import fr.esgi.coworkers.booking.application.model.CreateBookingRequest;
import fr.esgi.coworkers.booking.domain.Booking;

public interface CreateBooking {
    Booking handle(CreateBookingRequest request);
}
