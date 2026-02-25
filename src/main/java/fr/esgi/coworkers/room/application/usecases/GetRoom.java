package fr.esgi.coworkers.room.application.usecases;

import fr.esgi.coworkers.room.domain.Room;

public interface GetRoom {
    Room handle(Long id);
}
