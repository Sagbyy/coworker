package fr.esgi.coworkers.booking.infrastructure.rest;

import fr.esgi.coworkers.booking.application.model.CreateBookingRequest;
import fr.esgi.coworkers.booking.application.usecases.*;
import fr.esgi.coworkers.booking.infrastructure.rest.dto.BookingDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final CreateBooking createBooking;
    private final GetBooking getBooking;
    private final GetAllBookings getAllBookings;
    private final DeleteBooking deleteBooking;

    BookingController(
            CreateBooking createBooking,
            GetBooking getBooking,
            GetAllBookings getAllBookings,
            DeleteBooking deleteBooking
    ) {
        this.createBooking = createBooking;
        this.getBooking = getBooking;
        this.getAllBookings = getAllBookings;
        this.deleteBooking = deleteBooking;
    }

    @PostMapping
    ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody CreateBookingRequest request) {
        var booking = createBooking.handle(request);
        var dto = BookingDTO.from(booking);
        return ResponseEntity.created(URI.create("/api/bookings/" + dto.id())).body(dto);
    }

    @GetMapping
    ResponseEntity<List<BookingDTO>> getAllBookings(
            @RequestParam(required = false) Long roomId,
            @RequestParam(required = false) LocalDateTime from,
            @RequestParam(required = false) LocalDateTime to
    ) {
        var bookings = getAllBookings.handle(roomId, from, to).stream()
                .map(BookingDTO::from)
                .toList();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{bookingId}")
    ResponseEntity<BookingDTO> getBooking(@PathVariable Long bookingId) {
        var booking = getBooking.handle(bookingId);
        return ResponseEntity.ok(BookingDTO.from(booking));
    }

    @DeleteMapping("/{bookingId}")
    ResponseEntity<Void> deleteBooking(@PathVariable Long bookingId) {
        deleteBooking.handle(bookingId);
        return ResponseEntity.noContent().build();
    }
}
