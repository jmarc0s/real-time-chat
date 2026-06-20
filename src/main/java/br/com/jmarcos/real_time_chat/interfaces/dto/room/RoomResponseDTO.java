package br.com.jmarcos.real_time_chat.interfaces.dto.room;

import java.time.LocalDateTime;

public record RoomResponseDTO(Long id, String name, LocalDateTime createdAt) {
  
}
