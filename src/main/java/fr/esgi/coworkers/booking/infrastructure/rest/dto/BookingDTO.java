package fr.esgi.coworkers.booking.infrastructure.rest.dto;

import fr.esgi.coworkers.booking.domain.Booking;

import java.time.LocalDateTime;
import java.time.ZoneId;

public record BookingDTO(
        Long id,
        BookingRoomDTO room,
        BookingMemberDTO member,
        LocalDateTime startAt,
        LocalDateTime endAt,
        String title
) {
    private static final ZoneId ZONE = ZoneId.of("Europe/Paris");

    public static BookingDTO from(Booking booking) {
        return new BookingDTO(
                booking.getId(),
                new BookingRoomDTO(booking.getRoom().getId(), booking.getRoom().getName()),
                new BookingMemberDTO(booking.getMember().getId(), booking.getMember().getEmail()),
                LocalDateTime.ofInstant(booking.getStartAt(), ZONE),
                LocalDateTime.ofInstant(booking.getEndAt(), ZONE),
                booking.getTitle()
        );
    }

    public record BookingRoomDTO(Long id, String name) {
    }

    public record BookingMemberDTO(Long id, String email) {
    }
}
