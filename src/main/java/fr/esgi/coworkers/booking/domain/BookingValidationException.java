package fr.esgi.coworkers.booking.domain;

import java.util.List;

public class BookingValidationException extends RuntimeException {

    private final List<String> errors;

    public BookingValidationException(List<String> errors) {
        super(String.join("; ", errors));
        this.errors = List.copyOf(errors);
    }

    public List<String> getErrors() {
        return errors;
    }
}
