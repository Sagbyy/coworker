package fr.esgi.coworkers.member.infrastructure.rest.dto;

import fr.esgi.coworkers.member.domain.Member;

public record MemberDTO(
        Long id,
        String fullName,
        String email
) {
    public static MemberDTO from(Member member) {
        return new MemberDTO(member.getId(), member.getFullName(), member.getEmail());
    }
}
