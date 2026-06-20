package br.com.jmarcos.real_time_chat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.application.usecase.room.CreateRoomUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomsUseCase;
import br.com.jmarcos.real_time_chat.application.usecase.room.GetRoomByIdUseCase;

@Configuration
public class BeanConfig {
    @Bean
    public CreateRoomUseCase CreateRoomUseCase(RoomRepository repo) {
        return new CreateRoomUseCase(repo);
    }

    @Bean
    public GetRoomsUseCase GetRoomsUseCase(RoomRepository repo) {
        return new GetRoomsUseCase(repo);
    }

    @Bean
    public GetRoomByIdUseCase GetRoomByIdUseCase(RoomRepository repo) {
        return new GetRoomByIdUseCase(repo);
    }
}
