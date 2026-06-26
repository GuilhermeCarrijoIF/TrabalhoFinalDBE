package br.edu.ifgoiano.biblioteca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifgoiano.biblioteca.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
