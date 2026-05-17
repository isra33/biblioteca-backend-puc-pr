package com.posgraduacao.biblioteca.controller;

import com.posgraduacao.biblioteca.model.Livro;
import com.posgraduacao.biblioteca.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @PostMapping
    public Livro criar(@RequestBody Livro livro) {
        return livroService.criar(livro);
    }

    @GetMapping
    public List<Livro> listar(
            @RequestParam(required = false) String titulo,
            @RequestParam(defaultValue = "id") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direcao
    ) {
        return livroService.listar(titulo, ordenarPor, direcao);
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable Long id) {
        return livroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livro) {
        return livroService.atualizar(id, livro);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        livroService.excluir(id);
    }

    @PutMapping("/{livroId}/autor/{autorId}")
    public Livro associarAutor(@PathVariable Long livroId, @PathVariable Long autorId) {
        return livroService.associarAutor(livroId, autorId);
    }

    @DeleteMapping("/{livroId}/autor")
    public Livro removerAutor(@PathVariable Long livroId) {
        return livroService.removerAutor(livroId);
    }
}