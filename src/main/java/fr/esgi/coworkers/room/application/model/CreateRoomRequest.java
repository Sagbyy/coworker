package fr.esgi.coworkers.room.application.model;

import jakarta.validation.constraints.*;

public record CreateRoomRequest(
        @NotBlank(message = "{room.name.notblank}")
        @Size(min = 2, max = 60, message = "{room.name.size}")
        String name,

        @NotEmpty(message = "{room.capacity.notempty}")
        @Min(value = 1, message = "{room.capacity.size}")
        @Max(value = 50, message = "{room.capacity.size}")
        Integer capacity,

        Boolean hasProjector
) {
}
