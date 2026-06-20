package br.com.jmarcos.real_time_chat.application.usecase.room;

import java.time.LocalDateTime;

import br.com.jmarcos.real_time_chat.application.exceptions.ConflictException;
import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

public class CreateRoomUseCase {
    private final RoomRepository roomRepository;

    public CreateRoomUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room execute(String name) {
        if(this.roomRepository.existsByName(name)){
            throw new ConflictException("Name is already in use!");
        }

        Room room = new Room(
            null,
            name,
            LocalDateTime.now()
        );

        return this.roomRepository.save(room);
    }
}
