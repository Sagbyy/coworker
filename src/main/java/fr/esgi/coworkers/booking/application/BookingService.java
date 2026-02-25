package fr.esgi.coworkers.booking.application;

import fr.esgi.coworkers.booking.application.model.CreateBookingRequest;
import fr.esgi.coworkers.booking.domain.Booking;
import fr.esgi.coworkers.booking.domain.BookingValidator;
import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.member.domain.Member;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.room.domain.Room;
import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final MemberRepository memberRepository;
    private final BookingValidator bookingValidator;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository,
                          MemberRepository memberRepository,
                          BookingValidator bookingValidator) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.memberRepository = memberRepository;
        this.bookingValidator = bookingValidator;
    }

    public Booking create(CreateBookingRequest request) {
        bookingValidator.validate(request.startAt(), request.endAt(), request.roomId(), request.memberId());

        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new IllegalArgumentException("Salle introuvable avec l'id : " + request.roomId()));

        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new IllegalArgumentException("Membre introuvable avec l'id : " + request.memberId()));

        Booking booking = Booking.create(room, member, request.startAt(), request.endAt(), request.title());
        return bookingRepository.save(booking);
    }
}
