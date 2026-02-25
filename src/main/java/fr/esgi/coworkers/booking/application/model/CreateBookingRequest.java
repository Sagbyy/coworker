package fr.esgi.coworkers.booking.application.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateBookingRequest(
        @NotNull(message = "{booking.room.notnull}")
        Long roomId,

        @NotNull(message = "{booking.member.notnull}")
        Long memberId,

        @NotNull(message = "{booking.startat.notnull}")
        LocalDateTime startAt,

        @NotNull(message = "{booking.endat.notnull}")
        LocalDateTime endAt,

        @NotBlank(message = "{booking.title.notblank}")
        @Size(min = 3, max = 120, message = "{booking.title.size}")
        String title
) {
}
