package fr.esgi.coworkers.room.infrastructure.rest.dto;

import fr.esgi.coworkers.room.domain.Room;

public record RoomDTO(
        Long id,
        String name,
        Integer capacity,
        Boolean hasProjector
) {
    public static RoomDTO from(Room room) {
        return new RoomDTO(room.getId(), room.getName(), room.getCapacity(), room.getHasProjector());
    }
}
