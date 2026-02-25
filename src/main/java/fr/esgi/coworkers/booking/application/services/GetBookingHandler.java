package fr.esgi.coworkers.booking.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.booking.application.usecases.GetBooking;
import fr.esgi.coworkers.booking.domain.Booking;
import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class GetBookingHandler implements GetBooking {
    private final BookingRepository bookingRepository;

    GetBookingHandler(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Booking handle(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation introuvable avec l'id : " + id));
    }
}
