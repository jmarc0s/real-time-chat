package br.com.jmarcos.real_time_chat.application.usecase.message;

import java.time.LocalDateTime;

import br.com.jmarcos.real_time_chat.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.domain.Room;

public class SendMessageUseCase {
    private final MessageRepository messageRepository;
    private final RoomRepository roomRepository;

    public SendMessageUseCase(MessageRepository messageRepository, RoomRepository roomRepository) {
        this.messageRepository = messageRepository;
        this.roomRepository = roomRepository;
    }

    public Message execute(Long roomId, String sender, String content) {

        Message message = new Message(null, 
            null, 
            sender,
            content, 
            LocalDateTime.now()
        );

        message.setRoom(this.findRoomById(roomId));
        return this.messageRepository.save(message);
    }

    public Room findRoomById(Long id) {
        return this.roomRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Room not found"));
    }
}
