package fr.esgi.coworkers.member.application.services;

import fr.esgi.coworkers.common.exception.ResourceNotFoundException;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.application.usecases.GetMember;
import fr.esgi.coworkers.member.domain.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class GetMemberHandler implements GetMember {
    private final MemberRepository memberRepository;

    GetMemberHandler(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Member handle(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membre introuvable avec l'id : " + id));
    }
}
