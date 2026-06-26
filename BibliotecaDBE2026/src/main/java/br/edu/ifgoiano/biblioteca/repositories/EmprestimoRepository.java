package br.edu.ifgoiano.biblioteca.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifgoiano.biblioteca.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    List<Emprestimo> findByDataDevolucaoIsNull();
    List<Emprestimo> findByMembro_Id(Long membroId);
    List<Emprestimo> findByLivro_Id(Long livroId);
    long countByMembro_IdAndDataDevolucaoIsNull(Long membroId);
    boolean existsByLivro_IdAndDataDevolucaoIsNull(Long livroId);
    boolean existsByLivro_Id(Long livroId);
    boolean existsByMembro_Id(Long membroId);
}
