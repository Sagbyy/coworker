package fr.esgi.coworkers.member.application.services;

import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.application.usecases.GetAllMembers;
import fr.esgi.coworkers.member.domain.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
class GetAllMembersHandler implements GetAllMembers {
    private final MemberRepository memberRepository;

    GetAllMembersHandler(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Member> handle() {
        return memberRepository.findAll();
    }
}
