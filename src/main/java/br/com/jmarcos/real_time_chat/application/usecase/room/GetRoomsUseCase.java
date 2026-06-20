package br.com.jmarcos.real_time_chat.application.usecase.room;

import java.util.List;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

public class GetRoomsUseCase {
    private final RoomRepository roomRepository;

    public GetRoomsUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> execute() {
        return this.roomRepository.findAll();
    }
}
