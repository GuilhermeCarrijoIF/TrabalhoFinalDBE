package br.edu.ifgoiano.biblioteca.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifgoiano.biblioteca.exceptions.BusinessRuleException;
import br.edu.ifgoiano.biblioteca.exceptions.ResourceNotFoundException;
import br.edu.ifgoiano.biblioteca.model.Categoria;
import br.edu.ifgoiano.biblioteca.repositories.CategoriaRepository;
import br.edu.ifgoiano.biblioteca.repositories.LivroRepository;

@Service
public class CategoriaServices {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LivroRepository livroRepository;

    public Categoria create(Categoria categoria) {
        categoria.setId(null);
        validarNome(categoria.getNome());

        if (categoriaRepository.existsByNomeIgnoreCase(categoria.getNome())) {
            throw new BusinessRuleException("Já existe uma categoria com esse nome.");
        }

        return categoriaRepository.save(categoria);
    }

    public Categoria update(Categoria categoria) {
        Categoria entity = findById(categoria.getId());
        validarNome(categoria.getNome());

        entity.setNome(categoria.getNome());
        entity.setDescricao(categoria.getDescricao());

        return categoriaRepository.save(entity);
    }

    public void delete(Long id) {
        Categoria categoria = findById(id);

        if (livroRepository.existsByCategoria_Id(id)) {
            throw new BusinessRuleException(
                    "Não é possível excluir a categoria porque existem livros vinculados a ela.");
        }

        categoriaRepository.delete(categoria);
    }

    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há categoria cadastrada para o ID: " + id));
    }

    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BusinessRuleException("O nome da categoria é obrigatório.");
        }
    }
}
