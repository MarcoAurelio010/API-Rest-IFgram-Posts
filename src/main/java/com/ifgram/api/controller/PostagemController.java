package com.ifgram.api.controller;

import com.ifgram.api.model.Postagem;
import com.ifgram.api.service.PostagemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostagemController {

    private final PostagemService postagemService;

    public PostagemController(PostagemService postagemService) {
        this.postagemService = postagemService;
    }

    @GetMapping
    public List<Postagem> listar() {
        return postagemService.listar();
    }

    @PostMapping
    public Postagem criar(@RequestBody Postagem novaPostagem) {
        return postagemService.criar(novaPostagem);
    }

    @GetMapping("/{id}")
    public Postagem buscarPorId(@PathVariable Long id) {
        return postagemService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Postagem atualizar(@PathVariable Long id, @RequestBody Postagem atualizada) {
        return postagemService.atualizar(id, atualizada);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        postagemService.deletar(id);
        return "Postagem deletada com sucesso";
    }
}
