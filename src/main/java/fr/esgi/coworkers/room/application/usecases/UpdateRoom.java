package fr.esgi.coworkers.room.application.usecases;

import fr.esgi.coworkers.room.application.model.UpdateRoomRequest;
import fr.esgi.coworkers.room.domain.Room;

public interface UpdateRoom {
    Room handle(Long id, UpdateRoomRequest request);
}
