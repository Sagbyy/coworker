package fr.esgi.coworkers.room.infrastructure.persistence;

import fr.esgi.coworkers.room.domain.Room;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface SpringJpaRoomRepository extends JpaRepository<@NonNull Room, @NonNull Long> {
}
