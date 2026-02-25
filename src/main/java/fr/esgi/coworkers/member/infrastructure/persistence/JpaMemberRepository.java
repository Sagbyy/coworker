package fr.esgi.coworkers.member.infrastructure.persistence;

import fr.esgi.coworkers.member.application.gateways.MemberRepository;
import fr.esgi.coworkers.member.domain.Member;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
class JpaMemberRepository implements MemberRepository {
    private final SpringJpaMemberRepository jpaRepository;

    JpaMemberRepository(SpringJpaMemberRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Member save(Member member) {
        return jpaRepository.save(member);
    }

    @Override
    public Optional<Member> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Member> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
