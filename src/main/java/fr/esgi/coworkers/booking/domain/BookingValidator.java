package fr.esgi.coworkers.booking.domain;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Component
public class BookingValidator {

    private static final int MAX_DURATION_HOURS = 4;
    private static final LocalTime OPENING_TIME = LocalTime.of(8, 0);
    private static final LocalTime CLOSING_TIME = LocalTime.of(20, 0);
    private static final int MAX_BOOKINGS_PER_DAY = 3;
    private static final ZoneId ZONE = ZoneId.of("Europe/Paris");

    private final BookingRepository bookingRepository;

    public BookingValidator(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public void validate(Instant startAt, Instant endAt, Long roomId, Long memberId) {
        List<String> errors = new ArrayList<>();

        validateTemporalCoherence(startAt, endAt, errors);
        validateMaxDuration(startAt, endAt, errors);
        validateBusinessHours(startAt, endAt, errors);
        validateNotInPast(startAt, errors);
        validateNoOverlap(roomId, startAt, endAt, errors);
        validateDailyLimit(memberId, startAt, errors);

        if (!errors.isEmpty()) {
            throw new BookingValidationException(errors);
        }
    }

    private void validateTemporalCoherence(Instant startAt, Instant endAt, List<String> errors) {
        if (!endAt.isAfter(startAt)) {
            errors.add("La date de fin doit être strictement après la date de début");
        }
    }

    private void validateMaxDuration(Instant startAt, Instant endAt, List<String> errors) {
        if (Duration.between(startAt, endAt).toHours() > MAX_DURATION_HOURS) {
            errors.add("Une réservation ne peut pas dépasser 4 heures");
        }
    }

    private void validateBusinessHours(Instant startAt, Instant endAt, List<String> errors) {
        LocalTime localStart = startAt.atZone(ZONE).toLocalTime();
        LocalTime localEnd = endAt.atZone(ZONE).toLocalTime();

        if (localStart.isBefore(OPENING_TIME)) {
            errors.add("Une réservation ne peut pas commencer avant 08:00");
        }
        if (localEnd.isAfter(CLOSING_TIME)) {
            errors.add("Une réservation ne peut pas finir après 20:00");
        }
    }

    private void validateNotInPast(Instant startAt, List<String> errors) {
        if (startAt.isBefore(Instant.now())) {
            errors.add("Impossible de créer une réservation dans le passé");
        }
    }

    private void validateNoOverlap(Long roomId, Instant startAt, Instant endAt, List<String> errors) {
        if (bookingRepository.existsOverlappingBooking(roomId, startAt, endAt)) {
            errors.add("Cette salle est déjà réservée sur ce créneau");
        }
    }

    private void validateDailyLimit(Long memberId, Instant startAt, List<String> errors) {
        var dayStart = startAt.atZone(ZONE).toLocalDate().atStartOfDay(ZONE).toInstant();
        var dayEnd = dayStart.atZone(ZONE).plusDays(1).toInstant();

        long count = bookingRepository.countByMemberAndDay(memberId, dayStart, dayEnd);
        if (count >= MAX_BOOKINGS_PER_DAY) {
            errors.add("Un membre ne peut pas avoir plus de 3 réservations le même jour");
        }
    }
}
