package fr.esgi.coworkers.member.infrastructure.persistence;

import fr.esgi.coworkers.member.domain.Member;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface SpringJpaMemberRepository extends JpaRepository<@NonNull Member, @NonNull Long> {
}
