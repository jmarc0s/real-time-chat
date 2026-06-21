package br.com.jmarcos.real_time_chat.domain;

import java.time.LocalDateTime;

public class Message {
    private Long id;

    private Room room;

    private String sender;

    private String content;

    private LocalDateTime createdAt;

    public Message() {
    }

    public Message(Long id, Room room, String sender, String content, LocalDateTime createdAt) {
        this.id = id;
        this.room = room;
        this.sender = sender;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Room getRoom() {
        return this.room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
