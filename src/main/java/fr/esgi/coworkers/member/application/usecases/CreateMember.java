package fr.esgi.coworkers.member.application.usecases;

import fr.esgi.coworkers.member.application.model.CreateMemberRequest;
import fr.esgi.coworkers.member.domain.Member;

public interface CreateMember {
    Member handle(CreateMemberRequest request);
}
