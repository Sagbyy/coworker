package fr.esgi.coworkers.member.application.usecases;

import fr.esgi.coworkers.member.domain.Member;

import java.util.List;

public interface GetAllMembers {
    List<Member> handle();
}
