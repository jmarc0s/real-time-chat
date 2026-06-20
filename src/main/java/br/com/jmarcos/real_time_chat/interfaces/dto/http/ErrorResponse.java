package br.com.jmarcos.real_time_chat.interfaces.dto.http;

import java.time.LocalDateTime;

public record ErrorResponse(
        String message,
        Integer status,
        LocalDateTime timestamp
) {
}
