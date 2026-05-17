package com.posgraduacao.biblioteca.repository;

import com.posgraduacao.biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}