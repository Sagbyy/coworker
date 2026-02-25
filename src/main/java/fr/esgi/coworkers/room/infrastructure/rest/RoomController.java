package fr.esgi.coworkers.room.infrastructure.rest;

import fr.esgi.coworkers.room.application.model.CreateRoomRequest;
import fr.esgi.coworkers.room.application.model.UpdateRoomRequest;
import fr.esgi.coworkers.room.application.usecases.*;
import fr.esgi.coworkers.room.infrastructure.rest.dto.RoomDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final CreateRoom createRoom;
    private final GetRoom getRoom;
    private final GetAllRooms getAllRooms;
    private final UpdateRoom updateRoom;
    private final DeleteRoom deleteRoom;

    RoomController(
            CreateRoom createRoom,
            GetRoom getRoom,
            GetAllRooms getAllRooms,
            UpdateRoom updateRoom,
            DeleteRoom deleteRoom
    ) {
        this.createRoom = createRoom;
        this.getRoom = getRoom;
        this.getAllRooms = getAllRooms;
        this.updateRoom = updateRoom;
        this.deleteRoom = deleteRoom;
    }

    @PostMapping
    ResponseEntity<RoomDTO> createRoom(@Valid @RequestBody CreateRoomRequest request) {
        var room = createRoom.handle(request);
        var dto = RoomDTO.from(room);
        return ResponseEntity.created(URI.create("/api/rooms/" + dto.id())).body(dto);
    }

    @GetMapping
    ResponseEntity<List<RoomDTO>> getAllRooms() {
        var rooms = getAllRooms.handle().stream()
                .map(RoomDTO::from)
                .toList();
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{roomId}")
    ResponseEntity<RoomDTO> getRoom(@PathVariable Long roomId) {
        var room = getRoom.handle(roomId);
        return ResponseEntity.ok(RoomDTO.from(room));
    }

    @PutMapping("/{roomId}")
    ResponseEntity<RoomDTO> updateRoom(@PathVariable Long roomId,
                                       @Valid @RequestBody UpdateRoomRequest request) {
        var room = updateRoom.handle(roomId, request);
        return ResponseEntity.ok(RoomDTO.from(room));
    }

    @DeleteMapping("/{roomId}")
    ResponseEntity<Void> deleteRoom(@PathVariable Long roomId) {
        deleteRoom.handle(roomId);
        return ResponseEntity.noContent().build();
    }
}
