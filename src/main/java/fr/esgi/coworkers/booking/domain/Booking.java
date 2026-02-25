package fr.esgi.coworkers.booking.domain;

import fr.esgi.coworkers.member.domain.Member;
import fr.esgi.coworkers.room.domain.Room;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "booking")
@Access(AccessType.FIELD)
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "room", nullable = false)
    private Room room;

    @ManyToOne
    @JoinColumn(name = "member", nullable = false)
    private Member member;

    @Column(nullable = false)
    private Instant startAt;

    @Column(nullable = false)
    private Instant endAt;

    @Column(nullable = false, length = 120)
    private String title;

    protected Booking() {
    }

    private Booking(Room room, Member member, Instant startAt, Instant endAt, String title) {
        this.room = room;
        this.member = member;
        this.startAt = startAt;
        this.endAt = endAt;
        this.title = title;
    }

    public static Booking create(Room room, Member member, Instant startAt, Instant endAt, String title) {
        return new Booking(room, member, startAt, endAt, title);
    }

    public Long getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public Member getMember() {
        return member;
    }

    public Instant getStartAt() {
        return startAt;
    }

    public Instant getEndAt() {
        return endAt;
    }

    public String getTitle() {
        return title;
    }
}
