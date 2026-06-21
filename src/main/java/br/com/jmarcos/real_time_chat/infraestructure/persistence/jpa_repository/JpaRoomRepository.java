package br.com.jmarcos.real_time_chat.infraestructure.persistence.jpa_repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.RoomEntity;

public interface JpaRoomRepository extends JpaRepository<RoomEntity, Long> {
    boolean existsByName(String name);
}
