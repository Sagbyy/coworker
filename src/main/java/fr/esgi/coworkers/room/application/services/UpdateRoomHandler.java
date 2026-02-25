package fr.esgi.coworkers.room.application.services;

import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import fr.esgi.coworkers.room.application.model.UpdateRoomRequest;
import fr.esgi.coworkers.room.application.usecases.UpdateRoom;
import fr.esgi.coworkers.room.domain.Room;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class UpdateRoomHandler implements UpdateRoom {
    private final RoomRepository roomRepository;

    UpdateRoomHandler(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional
    public Room handle(Long id, UpdateRoomRequest request) {
        var room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable avec l'id : " + id));

        room.update(request.name(), request.capacity(), request.hasProjector());
        return roomRepository.save(room);
    }
}
