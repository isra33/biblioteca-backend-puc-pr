package com.posgraduacao.biblioteca.service;

import com.posgraduacao.biblioteca.exception.RecursoNaoEncontradoException;
import com.posgraduacao.biblioteca.model.Autor;
import com.posgraduacao.biblioteca.model.Livro;
import com.posgraduacao.biblioteca.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorService autorService;

    public Livro criar(Livro livro) {
        log.info("Criando livro: {}", livro.getTitulo());
        return livroRepository.save(livro);
    }

    public List<Livro> listar(String titulo, String ordenarPor, String direcao) {
        log.info("Listando livros com filtro titulo={}, ordenarPor={}, direcao={}", titulo, ordenarPor, direcao);

        Sort sort = direcao.equalsIgnoreCase("desc")
                ? Sort.by(ordenarPor).descending()
                : Sort.by(ordenarPor).ascending();

        List<Livro> livros = livroRepository.findAll(sort);

        if (titulo == null || titulo.isBlank()) {
            return livros;
        }

        return livros.stream()
                .filter(livro -> livro.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public Livro buscarPorId(Long id) {
        log.info("Buscando livro por ID: {}", id);
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado com ID: " + id));
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        log.info("Atualizando livro ID: {}", id);

        Livro livro = buscarPorId(id);

        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setIsbn(livroAtualizado.getIsbn());
        livro.setAnoPublicacao(livroAtualizado.getAnoPublicacao());

        return livroRepository.save(livro);
    }

    public void excluir(Long id) {
        log.warn("Excluindo livro ID: {}", id);

        Livro livro = buscarPorId(id);
        livroRepository.delete(livro);
    }

    public Livro associarAutor(Long livroId, Long autorId) {
        log.info("Associando livro ID {} ao autor ID {}", livroId, autorId);

        Livro livro = buscarPorId(livroId);
        Autor autor = autorService.buscarPorId(autorId);

        livro.setAutor(autor);

        return livroRepository.save(livro);
    }

    public Livro removerAutor(Long livroId) {
        log.warn("Removendo autor do livro ID {}", livroId);

        Livro livro = buscarPorId(livroId);
        livro.setAutor(null);

        return livroRepository.save(livro);
    }
}