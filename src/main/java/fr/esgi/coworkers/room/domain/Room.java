package fr.esgi.coworkers.room.domain;

import fr.esgi.coworkers.booking.domain.Booking;
import fr.esgi.coworkers.room.application.model.CreateRoomRequest;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "room")
@Access(AccessType.FIELD)
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer capacity;

    @Column(nullable = false)
    private Boolean hasProjector;

    @OneToMany(mappedBy="room")
    private Set<Booking> bookings;

    protected Room() {
    }

    private Room(String name, Integer capacity, Boolean hasProjector) {
        this.name = name;
        this.capacity = capacity;
        this.hasProjector = hasProjector;
    }

    public static Room create(CreateRoomRequest request) {
        return new Room(
                request.name(),
                request.capacity(),
                request.hasProjector()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Boolean getHasProjector() {
        return hasProjector;
    }

    public void update(String name, Integer capacity, Boolean hasProjector) {
        this.name = name;
        this.capacity = capacity;
        this.hasProjector = hasProjector;
    }
}
