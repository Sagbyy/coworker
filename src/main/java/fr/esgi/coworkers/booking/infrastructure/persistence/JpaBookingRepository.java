package fr.esgi.coworkers.booking.infrastructure.persistence;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.booking.domain.Booking;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class JpaBookingRepository implements BookingRepository {
    private final SpringJpaBookingRepository jpaRepository;

    JpaBookingRepository(SpringJpaBookingRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Booking save(Booking booking) {
        return jpaRepository.save(booking);
    }

    @Override
    public boolean existsOverlappingBooking(Long roomId, Instant startAt, Instant endAt) {
        return jpaRepository.existsOverlappingBooking(roomId, startAt, endAt);
    }

    @Override
    public long countByMemberAndDay(Long memberId, Instant dayStart, Instant dayEnd) {
        return jpaRepository.countByMemberAndDay(memberId, dayStart, dayEnd);
    }

    @Override
    public boolean existsByMemberIdAndStartAtAfter(Long memberId, Instant instant) {
        return jpaRepository.existsByMemberIdAndStartAtAfter(memberId, instant);
    }

    @Override
    public boolean existsByRoomIdAndStartAtAfter(Long roomId, Instant instant) {
        return jpaRepository.existsByRoomIdAndStartAtAfter(roomId, instant);
    }
}
