package br.com.jmarcos.real_time_chat.application.usecase.message;

import java.util.List;

import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.domain.Message;

public class GetMessagesByRoomIdUseCase {
    private final MessageRepository messageRepository;

    public GetMessagesByRoomIdUseCase(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public List<Message> execute(Long roomId) {
        return this.messageRepository.findByRoomId(roomId);
    }
}
