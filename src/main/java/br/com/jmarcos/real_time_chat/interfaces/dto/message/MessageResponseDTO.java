package br.com.jmarcos.real_time_chat.interfaces.dto.message;

import java.time.LocalDateTime;

import br.com.jmarcos.real_time_chat.domain.Message;

public record MessageResponseDTO(Long id, Long roomId, String sender, String content, LocalDateTime createdAt) {
    public MessageResponseDTO(Message message) {
        this(message.getId(), message.getRoom().getId(), message.getSender(), message.getContent(), message.getCreatedAt());
    }
}
