package br.com.jmarcos.real_time_chat.interfaces.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import br.com.jmarcos.real_time_chat.application.usecase.room.CreateRoomUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomByIdUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomsUseCase;
import br.com.jmarcos.real_time_chat.domain.Room;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomCreateRequestDTO;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomResponseDTO;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final CreateRoomUseCase createRoomUseCase;
    private final GetRoomsUseCase getRoomsUseCase;
    private final GetRoomByIdUseCase getRoomByIdUseCase;

    public RoomController(CreateRoomUseCase createRoomUseCase, GetRoomsUseCase getRoomsUseCase, GetRoomByIdUseCase getRoomByIdUseCase) {
        this.createRoomUseCase = createRoomUseCase;
        this.getRoomsUseCase = getRoomsUseCase;
        this.getRoomByIdUseCase = getRoomByIdUseCase;
    }

    @GetMapping
    public ResponseEntity<List<RoomResponseDTO>> listRooms() {
        return ResponseEntity.ok(this.getRoomsUseCase
            .execute()
            .stream()
            .map(RoomResponseDTO::new)
            .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDTO> listById(@PathVariable Long id) {
        return ResponseEntity.ok(new RoomResponseDTO(this.getRoomByIdUseCase.execute(id)));
    }

    @PostMapping
    public ResponseEntity<RoomResponseDTO> createRoom(@Valid @RequestBody RoomCreateRequestDTO request,
        UriComponentsBuilder uriBuilder) {

        Room room = this.createRoomUseCase.execute(request.name());

        URI uri = uriBuilder
                .path("/rooms/{id}")
                .buildAndExpand(room.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(new RoomResponseDTO(
                        room.getId(),
                        room.getName(),
                        room.getCreatedAt()
                ));
    }
}
