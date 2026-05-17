package com.posgraduacao.biblioteca.controller;

import com.posgraduacao.biblioteca.model.Autor;
import com.posgraduacao.biblioteca.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;

    @PostMapping
    public Autor criar(@RequestBody Autor autor) {
        return autorService.criar(autor);
    }

    @GetMapping
    public List<Autor> listar() {
        return autorService.listar();
    }

    @GetMapping("/{id}")
    public Autor buscarPorId(@PathVariable Long id) {
        return autorService.buscarPorId(id);
    }
}