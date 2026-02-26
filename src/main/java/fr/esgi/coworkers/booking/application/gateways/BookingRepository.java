package fr.esgi.coworkers.booking.application.gateways;

import fr.esgi.coworkers.booking.domain.Booking;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    Booking save(Booking booking);

    Optional<Booking> findById(Long id);

    List<Booking> findAllFiltered(Long roomId, Instant from, Instant to);

    void deleteById(Long id);

    boolean existsOverlappingBooking(Long roomId, Instant startAt, Instant endAt);

    long countByMemberAndDay(Long memberId, Instant dayStart, Instant dayEnd);

    boolean existsByMemberIdAndStartAtAfter(Long memberId, Instant instant);

    boolean existsByRoomIdAndStartAtAfter(Long roomId, Instant instant);
}
