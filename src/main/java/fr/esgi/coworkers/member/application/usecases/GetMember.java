package fr.esgi.coworkers.member.application.usecases;

import fr.esgi.coworkers.member.domain.Member;

public interface GetMember {
    Member handle(Long id);
}
