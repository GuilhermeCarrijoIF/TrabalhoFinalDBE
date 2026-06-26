package br.edu.ifgoiano.biblioteca.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifgoiano.biblioteca.exceptions.BusinessRuleException;
import br.edu.ifgoiano.biblioteca.exceptions.ResourceNotFoundException;
import br.edu.ifgoiano.biblioteca.model.Autor;
import br.edu.ifgoiano.biblioteca.model.Categoria;
import br.edu.ifgoiano.biblioteca.model.Livro;
import br.edu.ifgoiano.biblioteca.model.StatusLivro;
import br.edu.ifgoiano.biblioteca.repositories.AutorRepository;
import br.edu.ifgoiano.biblioteca.repositories.CategoriaRepository;
import br.edu.ifgoiano.biblioteca.repositories.EmprestimoRepository;
import br.edu.ifgoiano.biblioteca.repositories.LivroRepository;

@Service
public class LivroServices {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    public Livro create(Livro livro) {
        livro.setId(null);
        validarLivro(livro);

        if (livroRepository.existsByIsbn(livro.getIsbn())) {
            throw new BusinessRuleException("Já existe um livro com o ISBN informado.");
        }

        Autor autor = buscarAutor(livro.getAutor().getId());
        Categoria categoria = buscarCategoria(livro.getCategoria().getId());

        livro.setAutor(autor);
        livro.setCategoria(categoria);
        livro.setStatus(StatusLivro.DISPONIVEL);

        return livroRepository.save(livro);
    }

    public Livro update(Livro livro) {
        Livro entity = findById(livro.getId());
        validarLivro(livro);

        Autor autor = buscarAutor(livro.getAutor().getId());
        Categoria categoria = buscarCategoria(livro.getCategoria().getId());

        entity.setTitulo(livro.getTitulo());
        entity.setIsbn(livro.getIsbn());
        entity.setAnoPublicacao(livro.getAnoPublicacao());
        entity.setAutor(autor);
        entity.setCategoria(categoria);

        return livroRepository.save(entity);
    }

    public void delete(Long id) {
        Livro livro = findById(id);

        if (emprestimoRepository.existsByLivro_Id(id)) {
            throw new BusinessRuleException(
                    "Não é possível excluir o livro porque ele possui empréstimos registrados.");
        }

        livroRepository.delete(livro);
    }

    public Livro findById(Long id) {
        return livroRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há livro cadastrado para o ID: " + id));
    }

    public List<Livro> findAll() {
        return livroRepository.findAll();
    }

    public List<Livro> findByAutorId(Long autorId) {
        buscarAutor(autorId);
        return livroRepository.findByAutor_Id(autorId);
    }

    public List<Livro> findByCategoriaId(Long categoriaId) {
        buscarCategoria(categoriaId);
        return livroRepository.findByCategoria_Id(categoriaId);
    }

    private Autor buscarAutor(Long id) {
        return autorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há autor cadastrado para o ID: " + id));
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há categoria cadastrada para o ID: " + id));
    }

    private void validarLivro(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            throw new BusinessRuleException("O título do livro é obrigatório.");
        }
        if (livro.getIsbn() == null || livro.getIsbn().isBlank()) {
            throw new BusinessRuleException("O ISBN do livro é obrigatório.");
        }
        if (livro.getAutor() == null || livro.getAutor().getId() == null) {
            throw new BusinessRuleException("Informe o ID do autor do livro.");
        }
        if (livro.getCategoria() == null || livro.getCategoria().getId() == null) {
            throw new BusinessRuleException("Informe o ID da categoria do livro.");
        }
    }
}
