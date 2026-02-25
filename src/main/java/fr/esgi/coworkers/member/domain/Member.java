package fr.esgi.coworkers.member.domain;

import fr.esgi.coworkers.booking.domain.Booking;
import fr.esgi.coworkers.member.application.model.CreateMemberRequest;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.Set;

@Entity
@Table(name = "member")
@Access(AccessType.FIELD)
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy="member")
    private Set<Booking> bookings;

    protected Member() {
    }

    private Member(String fullName, String email, Instant createdAt) {
        this.fullName = fullName;
        this.email = email;
        this.createdAt = createdAt;
    }

    public static Member create(CreateMemberRequest request, Instant createdAt) {
        return new Member(
                request.fullName(),
                request.email(),
                createdAt
        );
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void update(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }
}
