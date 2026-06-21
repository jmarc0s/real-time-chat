package br.com.jmarcos.real_time_chat.interfaces.dto.message;

import jakarta.validation.constraints.NotBlank;

public record MessageRequestDTO(@NotBlank String sender, @NotBlank String content) {
}
