package br.edu.ifgoiano.biblioteca.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifgoiano.biblioteca.exceptions.BusinessRuleException;
import br.edu.ifgoiano.biblioteca.exceptions.ResourceNotFoundException;
import br.edu.ifgoiano.biblioteca.model.Emprestimo;
import br.edu.ifgoiano.biblioteca.model.Livro;
import br.edu.ifgoiano.biblioteca.model.Membro;
import br.edu.ifgoiano.biblioteca.model.StatusLivro;
import br.edu.ifgoiano.biblioteca.repositories.EmprestimoRepository;
import br.edu.ifgoiano.biblioteca.repositories.LivroRepository;
import br.edu.ifgoiano.biblioteca.repositories.MembroRepository;

@Service
public class EmprestimoServices {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private MembroRepository membroRepository;

    public Emprestimo create(Emprestimo emprestimo) {
        validarDados(emprestimo);

        Livro livro = buscarLivro(emprestimo.getLivro().getId());
        Membro membro = buscarMembro(emprestimo.getMembro().getId());

        long quantidadeAtivos = emprestimoRepository
                .countByMembro_IdAndDataDevolucaoIsNull(membro.getId());

        if (quantidadeAtivos >= 3) {
            throw new BusinessRuleException(
                    "O membro já possui o limite de 3 empréstimos ativos.");
        }

        if (livro.getStatus() != StatusLivro.DISPONIVEL
                || emprestimoRepository.existsByLivro_IdAndDataDevolucaoIsNull(livro.getId())) {
            throw new BusinessRuleException(
                    "O livro não está disponível para empréstimo.");
        }

        emprestimo.setId(null);
        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setDataDevolucao(null);

        livro.setStatus(StatusLivro.EMPRESTADO);
        livroRepository.save(livro);

        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo devolver(Long id) {
        Emprestimo emprestimo = findById(id);

        if (!emprestimo.estaAtivo()) {
            throw new BusinessRuleException("Esse empréstimo já foi devolvido.");
        }

        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimo.getLivro().setStatus(StatusLivro.DISPONIVEL);

        livroRepository.save(emprestimo.getLivro());
        return emprestimoRepository.save(emprestimo);
    }

    public void delete(Long id) {
        Emprestimo emprestimo = findById(id);

        if (emprestimo.estaAtivo()) {
            throw new BusinessRuleException(
                    "Um empréstimo ativo não pode ser excluído. Faça a devolução primeiro.");
        }

        emprestimoRepository.delete(emprestimo);
    }

    public Emprestimo findById(Long id) {
        return emprestimoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há empréstimo cadastrado para o ID: " + id));
    }

    public List<Emprestimo> findAll() {
        return emprestimoRepository.findAll();
    }

    public List<Emprestimo> findAtivos() {
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }

    public List<Emprestimo> findByMembroId(Long membroId) {
        buscarMembro(membroId);
        return emprestimoRepository.findByMembro_Id(membroId);
    }

    public List<Emprestimo> findByLivroId(Long livroId) {
        buscarLivro(livroId);
        return emprestimoRepository.findByLivro_Id(livroId);
    }

    private Livro buscarLivro(Long id) {
        return livroRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há livro cadastrado para o ID: " + id));
    }

    private Membro buscarMembro(Long id) {
        return membroRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há membro cadastrado para o ID: " + id));
    }

    private void validarDados(Emprestimo emprestimo) {
        if (emprestimo.getLivro() == null || emprestimo.getLivro().getId() == null) {
            throw new BusinessRuleException("Informe o ID do livro.");
        }
        if (emprestimo.getMembro() == null || emprestimo.getMembro().getId() == null) {
            throw new BusinessRuleException("Informe o ID do membro.");
        }
    }
}
