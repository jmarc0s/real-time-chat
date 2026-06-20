package br.com.jmarcos.real_time_chat.interfaces.dto.room;

import java.time.LocalDateTime;

import br.com.jmarcos.real_time_chat.domain.Room;

public record RoomResponseDTO(Long id, String name, LocalDateTime createdAt) {
  public RoomResponseDTO(Room room) {
    this(room.getId(), room.getName(), room.getCreatedAt());
  }
}
