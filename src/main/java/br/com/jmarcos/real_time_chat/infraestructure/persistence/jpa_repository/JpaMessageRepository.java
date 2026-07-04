package br.com.jmarcos.real_time_chat.infraestructure.persistence.jpa_repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.jmarcos.real_time_chat.infraestructure.persistence.entity.MessageEntity;

public interface JpaMessageRepository extends JpaRepository<MessageEntity, Long> {

    List<MessageEntity> findByRoomId(Long roomId);

    Optional<MessageEntity> findByIdAndRoomId(Long id, Long roomId);
    
}
