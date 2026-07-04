package br.com.jmarcos.real_time_chat.infraestructure.websocket;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import br.com.jmarcos.real_time_chat.application.usecase.message.SendMessageUseCase;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.interfaces.dto.message.MessageRequestDTO;

@Controller
public class ChatWebSocketController {

    private final SendMessageUseCase sendMessageUseCase;

    private final SimpMessagingTemplate messagingTemplate;

    public ChatWebSocketController(
            SendMessageUseCase sendMessageUseCase,
            SimpMessagingTemplate messagingTemplate) {

        this.sendMessageUseCase = sendMessageUseCase;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/rooms/{roomId}/messages")
    public void sendMessage(
            @DestinationVariable Long roomId,
            MessageRequestDTO request) {

        Message message = this.sendMessageUseCase.execute(roomId, request.sender(), request.content());

        messagingTemplate.convertAndSend(
                "/topic/rooms/" + roomId + "/messages",
                message
        );
    }
}
