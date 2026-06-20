package br.com.jmarcos.real_time_chat.infraestructure.persistence.repository_impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.RoomEntity;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.jpa_repository.JpaRoomRepository;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.mapper.RoomMapper;

@Repository
public class RoomRepositoryImpl implements RoomRepository {

    private final JpaRoomRepository jpaRoomRepository;

    public RoomRepositoryImpl(JpaRoomRepository jpaRoomRepository) {
        this.jpaRoomRepository = jpaRoomRepository;
    }

    @Override
    public Room save(Room room) {
        RoomEntity entity = RoomMapper.toEntity(room);
        RoomEntity saved = jpaRoomRepository.save(entity);
        return RoomMapper.toDomain(saved);
    }

    @Override
    public Optional<Room> findById(Long id) {
        return this.jpaRoomRepository.findById(id)
            .map(RoomMapper::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return this.jpaRoomRepository.existsByName(name);
    }

    @Override
    public List<Room> findAll() {
        return this.jpaRoomRepository.findAll()
            .stream()
            .map(RoomMapper::toDomain)
            .toList();
    }

}