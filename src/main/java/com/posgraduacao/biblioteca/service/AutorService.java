package com.posgraduacao.biblioteca.service;

import com.posgraduacao.biblioteca.exception.RecursoNaoEncontradoException;
import com.posgraduacao.biblioteca.model.Autor;
import com.posgraduacao.biblioteca.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;

    public Autor criar(Autor autor) {
        log.info("Criando autor: {}", autor.getNome());
        return autorRepository.save(autor);
    }

    public List<Autor> listar() {
        log.info("Listando autores");
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        log.info("Buscando autor por ID: {}", id);
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado com ID: " + id));
    }
}