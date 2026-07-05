package br.com.jmarcos.real_time_chat.application.usecase.room;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.exceptions.ConflictException;
import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class CreateRoomUseCaseTest {
    @InjectMocks
    private CreateRoomUseCase useCase;

    @Mock
    private RoomRepository roomRepository;

    @Test
    void shouldReturnCreatedRoomWhenSuccessful() {
        Room expectedRoom = this.createRoom();
        when(roomRepository.save(any(Room.class))).thenAnswer(invocation -> {
            Room room = invocation.getArgument(0);
            room.setId(1L);
            return room;
        });

        Room actualRoom = this.useCase.execute("Room 1");

        assertNotNull(actualRoom);
        assertEquals(expectedRoom.getId(), actualRoom.getId());
        assertEquals(expectedRoom.getName(), actualRoom.getName());
        assertNotNull(actualRoom.getCreatedAt());

        verify(roomRepository, times(1)).save(any(Room.class));
    }

    @Test
    void shouldThrowExceptionWhenRoomAlreadyExists() {
        when(roomRepository.existsByName(anyString())).thenReturn(true);

        assertThrows(ConflictException.class, () -> this.useCase.execute("Room 1"));

        verify(roomRepository, times(1)).existsByName(anyString());
    }

    private Room createRoom() {
        Room room = new Room();
        room.setId(1L);
        room.setName("Room 1");
        room.setCreatedAt(LocalDateTime.now());
        return room;
    }
}
