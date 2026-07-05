package br.com.jmarcos.real_time_chat.application.usecase.room;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class GetRoomsUseCaseTest {
    @InjectMocks
    private GetRoomsUseCase useCase;

    @Mock
    private RoomRepository roomRepository;

    @Test
    void shouldReturnRoomsListWhenSuccessful() {
        Room expectedRoom = this.createRoom();
        when(roomRepository.findAll()).thenReturn(List.of(this.createRoom()));

        List<Room> actualRooms = this.useCase.execute();

        assertNotNull(actualRooms);
        assertFalse(actualRooms.isEmpty());
        assertEquals(expectedRoom.getId(), actualRooms.get(0).getId());
        assertEquals(expectedRoom.getName(), actualRooms.get(0).getName());
        assertNotNull(actualRooms.get(0).getCreatedAt());

        verify(roomRepository, times(1)).findAll();
    }

    @Test
    void shouldThrowExceptionWhenRoomNotFound() {
        when(roomRepository.findAll()).thenReturn(List.of());

        List<Room> actualRooms = this.useCase.execute();

        assertNotNull(actualRooms);
        assertTrue(actualRooms.isEmpty());

        verify(roomRepository, times(1)).findAll();
    }

    private Room createRoom() {
        Room room = new Room();
        room.setId(1L);
        room.setName("Room 1");
        room.setCreatedAt(LocalDateTime.now());
        return room;
    }
}
