package br.com.jmarcos.real_time_chat.application.usecase.message;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class GetMessageByIdAndRoomIdUseCaseTest {

    @InjectMocks
    private GetMessageByIdAndRoomIdUseCase useCase;

    @Mock
    private MessageRepository messageRepository;

    @Test
    void shouldReturnMessageByIdAndRoomIdWhenSuccessful() {
        Message expectedMessage = this.createMessage();
        when(messageRepository.findByIdAndRoomId(anyLong(), anyLong())).thenReturn(Optional.of(this.createMessage()));

        Message actualMessage = this.useCase.execute(1L, 1L);

        assertNotNull(actualMessage);
        assertEquals(expectedMessage.getId(), actualMessage.getId());
        assertEquals(expectedMessage.getRoom().getId(), actualMessage.getRoom().getId());
        assertEquals(expectedMessage.getSender(), actualMessage.getSender());
        assertEquals(expectedMessage.getContent(), actualMessage.getContent());
        assertEquals(expectedMessage.getCreatedAt(), actualMessage.getCreatedAt());

        verify(messageRepository, times(1)).findByIdAndRoomId(anyLong(), anyLong());
    }

    @Test
    void shouldThrowExceptionWhenMessageNotFound() {
        when(messageRepository.findByIdAndRoomId(anyLong(), anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> this.useCase.execute(1L, 2L));

        verify(messageRepository, times(1)).findByIdAndRoomId(anyLong(), anyLong());
    }

    private Message createMessage() {
        Room room = new Room();
        
        room.setId(1L);
        Message message = new Message();
        message.setId(1L);
        message.setRoom(room);
        message.setSender("user1");
        message.setContent("Hello, World!");
        return message;
    }
}
