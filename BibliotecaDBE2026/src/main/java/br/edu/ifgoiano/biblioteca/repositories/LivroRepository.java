package br.edu.ifgoiano.biblioteca.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifgoiano.biblioteca.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    boolean existsByIsbn(String isbn);
    boolean existsByAutor_Id(Long autorId);
    boolean existsByCategoria_Id(Long categoriaId);
    List<Livro> findByAutor_Id(Long autorId);
    List<Livro> findByCategoria_Id(Long categoriaId);
}
