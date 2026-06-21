package br.com.jmarcos.real_time_chat.infraestructure.persistence.mapper;

import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.MessageEntity;

public class MessageMapper {
    public static Message toDomain(MessageEntity entity) {
        return new Message(
            entity.getId(),
            RoomMapper.toDomain(entity.getRoom()),
            entity.getSender(),
            entity.getContent(),
            entity.getCreatedAt()
        );
    }

    public static MessageEntity toEntity(Message domain) {
        return MessageEntity
            .builder()
            .id(domain.getId())
            .room(RoomMapper.toEntity(domain.getRoom()))
            .sender(domain.getSender())
            .content(domain.getContent())
            .createdAt(domain.getCreatedAt())
            .build();
    }
}
