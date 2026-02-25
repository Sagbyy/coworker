package fr.esgi.coworkers.room.application.services;

import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import fr.esgi.coworkers.room.application.usecases.GetRoom;
import fr.esgi.coworkers.room.domain.Room;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class GetRoomHandler implements GetRoom {
    private final RoomRepository roomRepository;

    GetRoomHandler(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Room handle(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable avec l'id : " + id));
    }
}
