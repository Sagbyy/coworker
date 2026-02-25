package fr.esgi.coworkers.booking.infrastructure.persistence;

import fr.esgi.coworkers.booking.domain.Booking;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
interface SpringJpaBookingRepository extends JpaRepository<@NonNull Booking, @NonNull Long> {

    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.room.id = :roomId AND b.startAt < :endAt AND b.endAt > :startAt")
    boolean existsOverlappingBooking(Long roomId, Instant startAt, Instant endAt);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.member.id = :memberId AND b.startAt >= :dayStart AND b.startAt < :dayEnd")
    long countByMemberAndDay(Long memberId, Instant dayStart, Instant dayEnd);

    boolean existsByMemberIdAndStartAtAfter(Long memberId, Instant instant);

    boolean existsByRoomIdAndStartAtAfter(Long roomId, Instant instant);
}
