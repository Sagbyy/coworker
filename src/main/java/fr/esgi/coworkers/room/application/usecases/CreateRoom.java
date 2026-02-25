package fr.esgi.coworkers.room.application.usecases;

import fr.esgi.coworkers.room.application.model.CreateRoomRequest;
import fr.esgi.coworkers.room.domain.Room;

public interface CreateRoom {
    Room handle(CreateRoomRequest request);
}
