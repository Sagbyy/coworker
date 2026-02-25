package fr.esgi.coworkers.member.application.services;

import fr.esgi.coworkers.booking.application.gateways.BookingRepository;
import fr.esgi.coworkers.common.exception.ConflictException;
import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.application.usecases.DeleteMember;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class DeleteMemberHandler implements DeleteMember {
    private final MemberRepository memberRepository;
    private final BookingRepository bookingRepository;

    DeleteMemberHandler(MemberRepository memberRepository, BookingRepository bookingRepository) {
        this.memberRepository = memberRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public void handle(Long id) {
        memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable avec l'id : " + id));

        if (bookingRepository.existsByMemberIdAndStartAtAfter(id, Instant.now())) {
            throw new ConflictException("Impossible de supprimer un membre ayant des réservations futures");
        }

        memberRepository.deleteById(id);
    }
}
