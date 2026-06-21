package br.com.jmarcos.real_time_chat.infraestructure.persistence.repository_impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import br.com.jmarcos.real_time_chat.application.repository.MessageRepository;
import br.com.jmarcos.real_time_chat.domain.Message;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.MessageEntity;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.jpa_repository.JpaMessageRepository;
import br.com.jmarcos.real_time_chat.infraestructure.persistence.mapper.MessageMapper;

@Repository
public class MessageRepositoryImpl implements MessageRepository {

    private final JpaMessageRepository jpaMessageRepository;

    public MessageRepositoryImpl(JpaMessageRepository jpaMessageRepository) {
        this.jpaMessageRepository = jpaMessageRepository;
    }

    @Override
    public Message save(Message message) {
        MessageEntity entity = MessageMapper.toEntity(message);
        MessageEntity saved = jpaMessageRepository.save(entity);
        return MessageMapper.toDomain(saved);
    }

    @Override
    public Optional<Message> findById(Long id) {
        return this.jpaMessageRepository.findById(id)
            .map(MessageMapper::toDomain);
    }

    @Override
    public List<Message> findByRoomId(Long roomId) {
        return this.jpaMessageRepository.findByRoomId(roomId)
            .stream()
            .map(MessageMapper::toDomain)
            .toList();
    }

    @Override
    public Optional<Message> findByIdAndRoomId(Long id, Long roomId) {
        return this.jpaMessageRepository.findByIdAndRoomId(id, roomId)
            .map(MessageMapper::toDomain);
    }
    
}
