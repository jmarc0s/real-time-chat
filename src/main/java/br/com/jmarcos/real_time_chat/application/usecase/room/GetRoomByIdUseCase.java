package br.com.jmarcos.real_time_chat.application.usecase.room;

import br.com.jmarcos.real_time_chat.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

public class GetRoomByIdUseCase {
    private final RoomRepository roomRepository;

    public GetRoomByIdUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room execute(Long id) {
        return this.roomRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Room not found"));
    }
}
