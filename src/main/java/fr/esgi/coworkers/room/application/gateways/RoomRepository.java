package fr.esgi.coworkers.room.application.gateways;

import fr.esgi.coworkers.room.domain.Room;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    Room save(Room room);
    Optional<Room> findById(Long id);
    List<Room> findAll();
    void deleteById(Long id);
}
