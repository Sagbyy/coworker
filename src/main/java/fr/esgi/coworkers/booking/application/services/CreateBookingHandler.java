package fr.esgi.coworkers.booking.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.booking.application.model.CreateBookingRequest;
import fr.esgi.coworkers.booking.application.usecases.CreateBooking;
import fr.esgi.coworkers.booking.domain.Booking;
import fr.esgi.coworkers.booking.domain.BookingValidator;
import fr.esgi.coworkers.shared.exception.ResourceNotFoundException;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;

@Service
class CreateBookingHandler implements CreateBooking {
    private static final ZoneId ZONE = ZoneId.of("Europe/Paris");

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final MemberRepository memberRepository;
    private final BookingValidator bookingValidator;

    CreateBookingHandler(BookingRepository bookingRepository,
                         RoomRepository roomRepository,
                         MemberRepository memberRepository,
                         BookingValidator bookingValidator) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.memberRepository = memberRepository;
        this.bookingValidator = bookingValidator;
    }

    @Override
    @Transactional
    public Booking handle(CreateBookingRequest request) {
        var startAt = request.startAt().atZone(ZONE).toInstant();
        var endAt = request.endAt().atZone(ZONE).toInstant();

        bookingValidator.validate(startAt, endAt, request.roomId(), request.memberId());

        var room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle introuvable avec l'id : " + request.roomId()));

        var member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable avec l'id : " + request.memberId()));

        var booking = Booking.create(room, member, startAt, endAt, request.title());
        return bookingRepository.save(booking);
    }
}
