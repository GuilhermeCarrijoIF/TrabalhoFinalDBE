package br.edu.ifgoiano.biblioteca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifgoiano.biblioteca.model.Membro;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}
