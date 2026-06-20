package br.com.jmarcos.real_time_chat.application.repository;

import java.util.List;
import java.util.Optional;

import br.com.jmarcos.real_time_chat.domain.Room;

public interface RoomRepository {
    Room save(Room room);

    Optional<Room> findById(Long id);

    boolean existsByName(String name);

    List<Room> findAll();
}
