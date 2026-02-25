package fr.esgi.coworkers.room.application.usecases;

import fr.esgi.coworkers.room.domain.Room;

import java.util.List;

public interface GetAllRooms {
    List<Room> handle();
}
