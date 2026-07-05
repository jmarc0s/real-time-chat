package br.com.jmarcos.real_time_chat.application.usecase.message;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class GetMessagesByRoomIdUseCaseTest {
    @InjectMocks
    private GetMessagesByRoomIdUseCase useCase;

    @Mock
    private MessageRepository messageRepository;

    @Test
    void shouldReturnMessagesByRoomIdWhenSuccessful() {
        Message expectedMessage = this.createMessage();
        when(messageRepository.findByRoomId(anyLong())).thenReturn(List.of(this.createMessage()));

        List<Message> actualMessages = this.useCase.execute(1L);

        assertNotNull(actualMessages);
        assertFalse(actualMessages.isEmpty());
        assertEquals(expectedMessage.getId(), actualMessages.get(0).getId());
        assertEquals(expectedMessage.getRoom().getId(), actualMessages.get(0).getRoom().getId());
        assertEquals(expectedMessage.getSender(), actualMessages.get(0).getSender());
        assertEquals(expectedMessage.getContent(), actualMessages.get(0).getContent());
        assertEquals(expectedMessage.getCreatedAt(), actualMessages.get(0).getCreatedAt());

        verify(messageRepository, times(1)).findByRoomId(anyLong());
    }
    
    @Test
    void shouldReturnAnEmptyListWhenNoMessageIsFound() {
        when(messageRepository.findByRoomId(anyLong())).thenReturn(List.of());

        List<Message> actualMessages = this.useCase.execute(1L);

        assertNotNull(actualMessages);
        assertTrue(actualMessages.isEmpty());
        verify(messageRepository, times(1)).findByRoomId(anyLong());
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
