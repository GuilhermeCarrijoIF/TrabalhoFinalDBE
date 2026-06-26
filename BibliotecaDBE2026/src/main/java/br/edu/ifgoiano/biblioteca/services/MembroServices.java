package br.edu.ifgoiano.biblioteca.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifgoiano.biblioteca.exceptions.BusinessRuleException;
import br.edu.ifgoiano.biblioteca.exceptions.ResourceNotFoundException;
import br.edu.ifgoiano.biblioteca.model.Membro;
import br.edu.ifgoiano.biblioteca.repositories.EmprestimoRepository;
import br.edu.ifgoiano.biblioteca.repositories.MembroRepository;

@Service
public class MembroServices {

    @Autowired
    private MembroRepository membroRepository;

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    public Membro create(Membro membro) {
        membro.setId(null);
        validarNome(membro.getNome());

        if (membro.getDataCadastro() == null) {
            membro.setDataCadastro(LocalDate.now());
        }

        return membroRepository.save(membro);
    }

    public Membro update(Membro membro) {
        Membro entity = findById(membro.getId());
        validarNome(membro.getNome());

        entity.setNome(membro.getNome());
        entity.setEndereco(membro.getEndereco());
        entity.setTelefone(membro.getTelefone());

        return membroRepository.save(entity);
    }

    public void delete(Long id) {
        Membro membro = findById(id);

        if (emprestimoRepository.existsByMembro_Id(id)) {
            throw new BusinessRuleException(
                    "Não é possível excluir o membro porque ele possui empréstimos registrados.");
        }

        membroRepository.delete(membro);
    }

    public Membro findById(Long id) {
        return membroRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Não há membro cadastrado para o ID: " + id));
    }

    public List<Membro> findAll() {
        return membroRepository.findAll();
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BusinessRuleException("O nome do membro é obrigatório.");
        }
    }
}
