package fr.esgi.coworkers.member.application.services;

import fr.esgi.coworkers.member.application.model.CreateMemberRequest;
import fr.esgi.coworkers.member.application.usecases.CreateMember;
import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.domain.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class CreateMemberHandler implements CreateMember {
    private final MemberRepository memberRepository;

    CreateMemberHandler(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    @Transactional
    public Member handle(CreateMemberRequest request) {
        var member = Member.create(request, Instant.now());
        memberRepository.save(member);
        return member;
    }
}
