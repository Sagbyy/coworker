package fr.esgi.coworkers.member.application.services;

import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.application.model.UpdateMemberRequest;
import fr.esgi.coworkers.member.application.usecases.UpdateMember;
import fr.esgi.coworkers.member.domain.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class UpdateMemberHandler implements UpdateMember {
    private final MemberRepository memberRepository;

    UpdateMemberHandler(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    @Transactional
    public Member handle(Long id, UpdateMemberRequest request) {
        var member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable avec l'id : " + id));

        member.update(request.fullName(), request.email());
        return memberRepository.save(member);
    }
}
