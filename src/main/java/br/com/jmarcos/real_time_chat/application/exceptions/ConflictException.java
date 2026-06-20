package br.com.jmarcos.real_time_chat.application.exceptions;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) { super(message); }
}
