package fr.esgi.coworkers.room.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.common.exception.ConflictException;
import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import fr.esgi.coworkers.room.application.usecases.DeleteRoom;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class DeleteRoomHandler implements DeleteRoom {
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    DeleteRoomHandler(RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public void handle(Long id) {
        roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable avec l'id : " + id));

        if (bookingRepository.existsByRoomIdAndStartAtAfter(id, Instant.now())) {
            throw new ConflictException("Impossible de supprimer une salle ayant des réservations futures");
        }

        roomRepository.deleteById(id);
    }
}
