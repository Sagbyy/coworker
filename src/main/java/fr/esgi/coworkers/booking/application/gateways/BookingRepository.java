package fr.esgi.coworkers.booking.application.gateways;

import fr.esgi.coworkers.booking.domain.Booking;

import java.time.Instant;

public interface BookingRepository {
    Booking save(Booking booking);
    boolean existsOverlappingBooking(Long roomId, Instant startAt, Instant endAt);
    long countByMemberAndDay(Long memberId, Instant dayStart, Instant dayEnd);
    boolean existsByMemberIdAndStartAtAfter(Long memberId, Instant instant);
    boolean existsByRoomIdAndStartAtAfter(Long roomId, Instant instant);
}
