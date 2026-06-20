package br.com.jmarcos.real_time_chat.interfaces.dto.room;

import jakarta.validation.constraints.NotBlank;

public record RoomCreateRequestDTO (@NotBlank String name) {
  
}
