package br.com.jmarcos.real_time_chat.application.usecase.message;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.real_time_chat.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.application.repository.RoomRepository;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.domain.Room;

@ExtendWith(MockitoExtension.class)
public class SendMessageUseCaseTest {
    @InjectMocks
    private SendMessageUseCase useCase;

    @Mock
    private MessageRepository messageRepository;

    @Mock
    private RoomRepository roomRepository;

    @Test
    void shouldReturnCreatedMessageWhenSuccessful() {
        Message expectedMessage = this.createMessage();
        when(roomRepository.findById(anyLong())).thenReturn(java.util.Optional.of(expectedMessage.getRoom()));
        when(messageRepository.save(any(Message.class))).thenAnswer(invocation -> {
            Message message = invocation.getArgument(0);
            message.setId(1L);
            return message;
        });

        Message actualMessage = this.useCase.execute(1L, "user1", "Hello, World!");

        assertNotNull(actualMessage);
        assertEquals(expectedMessage.getId(), actualMessage.getId());
        assertEquals(expectedMessage.getRoom().getId(), actualMessage.getRoom().getId());
        assertEquals(expectedMessage.getSender(), actualMessage.getSender());
        assertEquals(expectedMessage.getContent(), actualMessage.getContent());
        assertNotNull(actualMessage.getCreatedAt());

        verify(roomRepository, times(1)).findById(anyLong());
        verify(messageRepository, times(1)).save(any(Message.class));
    }

    @Test
    void shouldThrowExceptionWhenRoomNotFound() {
        when(roomRepository.findById(anyLong())).thenReturn(java.util.Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> this.useCase.execute(1L, "user1", "Hello, World!"));

        verify(roomRepository, times(1)).findById(anyLong());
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
