package com.ifgram.api.exception;

public class PostagemNotFoundException extends RuntimeException {
    public PostagemNotFoundException(Long id) {
        super("Postagem com ID " + id + " não encontrada");
    }
}