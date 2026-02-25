package fr.esgi.coworkers.member.application.usecases;

import fr.esgi.coworkers.member.application.model.UpdateMemberRequest;
import fr.esgi.coworkers.member.domain.Member;

public interface UpdateMember {
    Member handle(Long id, UpdateMemberRequest request);
}
