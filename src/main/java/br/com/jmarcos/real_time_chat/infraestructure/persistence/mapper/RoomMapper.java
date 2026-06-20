package br.com.jmarcos.real_time_chat.infraestructure.persistence.mapper;

import br.com.jmarcos.real_time_chat.domain.Room;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.RoomEntity;

public class RoomMapper {
    public static Room toDomain(RoomEntity entity) {
        return new Room(
            entity.getId(),
            entity.getName(),
            entity.getCreatedAt()
        );
    }

    public static RoomEntity toEntity(Room domain) {
        return RoomEntity
            .builder()
            .id(domain.getId())
            .name(domain.getName())
            .createdAt(domain.getCreatedAt())
            .build();
    }
}