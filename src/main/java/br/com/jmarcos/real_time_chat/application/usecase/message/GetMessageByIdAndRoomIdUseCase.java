package br.com.jmarcos.real_time_chat.application.usecase.message;

import br.com.jmarcos.real_time_chat.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.domain.Message;

public class GetMessageByIdAndRoomIdUseCase {
    private final MessageRepository messageRepository;

    public GetMessageByIdAndRoomIdUseCase(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message execute(Long id, Long roomId) {
        return this.messageRepository.findByIdAndRoomId(id, roomId)
            .orElseThrow(() -> new ResourceNotFoundException("Message not found"));
    }
}
