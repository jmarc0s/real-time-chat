package br.com.jmarcos.real_time_chat.interfaces.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.jmarcos.real_time_chat.application.usecase.room.CreateRoomUseCase;
import br.com.jmarcos.real_time_chat.domain.Room;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomCreateRequestDTO;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomResponseDTO;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final CreateRoomUseCase createRoomUseCase;

    public RoomController(CreateRoomUseCase createRoomUseCase) {
        this.createRoomUseCase = createRoomUseCase;
    }

    @PostMapping
    public ResponseEntity<RoomResponseDTO> createRoom(@Valid @RequestBody RoomCreateRequestDTO request) {

        Room room = this.createRoomUseCase.execute(request.name());

        return ResponseEntity.ok(new RoomResponseDTO(room.getId(), room.getName(), room.getCreatedAt()));
    }
}
