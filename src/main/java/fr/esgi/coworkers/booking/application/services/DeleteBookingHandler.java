package fr.esgi.coworkers.booking.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.booking.application.usecases.DeleteBooking;
import fr.esgi.coworkers.common.exception.ConflictException;
import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class DeleteBookingHandler implements DeleteBooking {
    private final BookingRepository bookingRepository;

    DeleteBookingHandler(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public void handle(Long id) {
        var booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation introuvable avec l'id : " + id));

        if (!booking.getStartAt().isAfter(Instant.now())) {
            throw new ConflictException("Impossible d'annuler une réservation déjà commencée ou passée");
        }

        bookingRepository.deleteById(id);
    }
}
