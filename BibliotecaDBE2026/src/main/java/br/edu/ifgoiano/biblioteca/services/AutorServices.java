package br.edu.ifgoiano.biblioteca.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifgoiano.biblioteca.exceptions.BusinessRuleException;
import br.edu.ifgoiano.biblioteca.exceptions.ResourceNotFoundException;
import br.edu.ifgoiano.biblioteca.model.Autor;
import br.edu.ifgoiano.biblioteca.repositories.AutorRepository;
import br.edu.ifgoiano.biblioteca.repositories.LivroRepository;

@Service
public class AutorServices {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    public Autor create(Autor autor) {
        autor.setId(null);
        validarNome(autor.getNome());
        return autorRepository.save(autor);
    }

    public Autor update(Autor autor) {
        Autor entity = findById(autor.getId());
        validarNome(autor.getNome());

        entity.setNome(autor.getNome());
        entity.setNacionalidade(autor.getNacionalidade());
        entity.setDataNascimento(autor.getDataNascimento());

        return autorRepository.save(entity);
    }

    public void delete(Long id) {
        Autor autor = findById(id);

        if (livroRepository.existsByAutor_Id(id)) {
            throw new BusinessRuleException(
                    "Não é possível excluir o autor porque existem livros vinculados a ele.");
        }

        autorRepository.delete(autor);
    }

    public Autor findById(Long id) {
        return autorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há autor cadastrado para o ID: " + id));
    }

    public List<Autor> findAll() {
        return autorRepository.findAll();
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BusinessRuleException("O nome do autor é obrigatório.");
        }
    }
}
