package fr.esgi.coworkers.room.application.services;

import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import fr.esgi.coworkers.room.application.model.CreateRoomRequest;
import fr.esgi.coworkers.room.application.usecases.CreateRoom;
import fr.esgi.coworkers.room.domain.Room;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class CreateRoomHandler implements CreateRoom {
    private final RoomRepository roomRepository;

    CreateRoomHandler(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional
    public Room handle(CreateRoomRequest request) {
        var room = Room.create(request);
        return roomRepository.save(room);
    }
}
