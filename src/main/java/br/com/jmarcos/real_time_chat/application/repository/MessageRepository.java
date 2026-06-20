package br.com.jmarcos.real_time_chat.application.repository;

import java.util.Optional;

import br.com.jmarcos.real_time_chat.domain.Message;

public interface MessageRepository {
    Message save(Message message);

    Optional<Message> findById(Long id);
}
