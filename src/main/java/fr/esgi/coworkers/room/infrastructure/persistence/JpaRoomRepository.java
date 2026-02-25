package fr.esgi.coworkers.room.infrastructure.persistence;

import fr.esgi.coworkers.room.application.gateways.RoomRepository;
import fr.esgi.coworkers.room.domain.Room;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
class JpaRoomRepository implements RoomRepository {
    private final SpringJpaRoomRepository jpaRepository;

    JpaRoomRepository(SpringJpaRoomRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Room save(Room room) {
        return jpaRepository.save(room);
    }

    @Override
    public Optional<Room> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Room> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
