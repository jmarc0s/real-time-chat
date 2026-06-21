package br.com.jmarcos.real_time_chat.interfaces.controller;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import br.com.jmarcos.real_time_chat.application.usecase.message.GetMessageByIdAndRoomIdUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.message.GetMessagesByRoomIdUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.message.SendMessageUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.CreateRoomUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomByIdUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomsUseCase;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.domain.Room;
import br.com.jmarcos.real_time_chat.interfaces.dto.message.MessageRequestDTO;
import br.com.jmarcos.real_time_chat.interfaces.dto.message.MessageResponseDTO;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomCreateRequestDTO;
import br.com.jmarcos.real_time_chat.interfaces.dto.room.RoomResponseDTO;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final CreateRoomUseCase createRoomUseCase;
    private final GetRoomsUseCase getRoomsUseCase;
    private final GetRoomByIdUseCase getRoomByIdUseCase;
    private final SendMessageUseCase sendMessageUseCase;
    private final GetMessagesByRoomIdUseCase getMessagesByRoomIdUseCase;
    private final GetMessageByIdAndRoomIdUseCase getMessageByIdAndRoomIdUseCase;

    public RoomController(CreateRoomUseCase createRoomUseCase, GetRoomsUseCase getRoomsUseCase, GetRoomByIdUseCase getRoomByIdUseCase, SendMessageUseCase sendMessageUseCase, GetMessagesByRoomIdUseCase getMessagesByRoomIdUseCase, GetMessageByIdAndRoomIdUseCase getMessageByIdAndRoomIdUseCase) {
        this.createRoomUseCase = createRoomUseCase;
        this.getRoomsUseCase = getRoomsUseCase;
        this.getRoomByIdUseCase = getRoomByIdUseCase;
        this.sendMessageUseCase = sendMessageUseCase;
        this.getMessagesByRoomIdUseCase = getMessagesByRoomIdUseCase;
        this.getMessageByIdAndRoomIdUseCase = getMessageByIdAndRoomIdUseCase;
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

    @PostMapping("{id}/messages")
    public ResponseEntity<MessageResponseDTO> sendMessage(@PathVariable Long id, @RequestBody @Valid MessageRequestDTO request,
        UriComponentsBuilder uriBuilder) {
        Message message = new Message(null, 
            new Room(id, null, null), 
            request.sender(),
            request.content(), 
            LocalDateTime.now()
        );

        message = this.sendMessageUseCase.execute(message);

        URI uri = uriBuilder
        .path("/rooms/" + id + "/messages/{id}")
        .buildAndExpand(message.getId())
        .toUri();

        return ResponseEntity.created(uri).body(new MessageResponseDTO(message));
    }

    @GetMapping("{id}/messages")
    public ResponseEntity<List<MessageResponseDTO>> listMessages(@PathVariable Long id) {
        return ResponseEntity.ok(this.getMessagesByRoomIdUseCase
            .execute(id)
            .stream()
            .map(MessageResponseDTO::new)
            .toList());
    }

    @GetMapping("{id}/messages/{message_id}")
    public ResponseEntity<MessageResponseDTO> listMessagesByIdAndRoomId(@PathVariable Long id, @PathVariable(name = "message_id") Long messageId) {
        Message message = this.getMessageByIdAndRoomIdUseCase.execute(id, messageId);
        return ResponseEntity.ok(new MessageResponseDTO(message));
    }
}
