package br.com.jmarcos.real_time_chat.application.usecase.room;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class GetRoomByIdUseCaseTest {
    @InjectMocks
    private GetRoomByIdUseCase useCase;

    @Mock
    private RoomRepository roomRepository;

    @Test
    void shouldReturnRoomWhenSuccessful() {
        Room expectedRoom = this.createRoom();
        when(roomRepository.findById(anyLong())).thenReturn(Optional.of(this.createRoom()));


        Room actualRoom = this.useCase.execute(1L);

        assertNotNull(actualRoom);
        assertEquals(expectedRoom.getId(), actualRoom.getId());
        assertEquals(expectedRoom.getName(), actualRoom.getName());
        assertNotNull(actualRoom.getCreatedAt());

        verify(roomRepository, times(1)).findById(anyLong());
    }

    @Test
    void shouldThrowExceptionWhenRoomNotFound() {
        when(roomRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> this.useCase.execute(1L));

        verify(roomRepository, times(1)).findById(anyLong());
    }
    
    private Room createRoom() {
        Room room = new Room();
        room.setId(1L);
        room.setName("Room 1");
        room.setCreatedAt(LocalDateTime.now());
        return room;
    }

}
