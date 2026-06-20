package br.com.jmarcos.real_time_chat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.application.usecase.room.CreateRoomUseCase;

@Configuration
public class BeanConfig {
    @Bean
    public CreateRoomUseCase CreateRoomUseCase(RoomRepository repo) {
        return new CreateRoomUseCase(repo);
    }
}
