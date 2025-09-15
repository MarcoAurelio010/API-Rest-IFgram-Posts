package com.ifgram.api.service;

import com.ifgram.api.model.Postagem;
import com.ifgram.api.exception.PostagemNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostagemService {

    private List<Postagem> postagens = new ArrayList<>();
    private Long nextId = 1L;

    public List<Postagem> listar() {
        return postagens;
    }

    public Postagem criar(Postagem novaPostagem) {
        novaPostagem.setId(nextId++);
        novaPostagem.setDataCriacao(LocalDateTime.now());
        postagens.add(novaPostagem);
        return novaPostagem;
    }

    public Postagem buscarPorId(Long id) {
        return postagens.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new PostagemNotFoundException(id));
    }

    public Postagem atualizar(Long id, Postagem atualizada) {
        Postagem postagem = buscarPorId(id);
        postagem.setTitulo(atualizada.getTitulo());
        postagem.setConteudo(atualizada.getConteudo());
        return postagem;
    }

    public void deletar(Long id) {
        Postagem postagem = buscarPorId(id);
        postagens.remove(postagem);
    }
}
