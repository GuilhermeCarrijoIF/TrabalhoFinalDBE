package br.edu.ifgoiano.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifgoiano.biblioteca.model.Emprestimo;
import br.edu.ifgoiano.biblioteca.services.EmprestimoServices;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoServices emprestimoServices;

    @PostMapping
    public ResponseEntity<Emprestimo> create(@RequestBody Emprestimo emprestimo) {
        Emprestimo entity = emprestimoServices.create(emprestimo);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<Emprestimo> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(emprestimoServices.devolver(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        emprestimoServices.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Emprestimo> findById(@PathVariable Long id) {
        return ResponseEntity.ok(emprestimoServices.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Emprestimo>> findAll() {
        return ResponseEntity.ok(emprestimoServices.findAll());
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Emprestimo>> findAtivos() {
        return ResponseEntity.ok(emprestimoServices.findAtivos());
    }

    @GetMapping("/membro/{id}")
    public ResponseEntity<List<Emprestimo>> findByMembroId(@PathVariable Long id) {
        return ResponseEntity.ok(emprestimoServices.findByMembroId(id));
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<List<Emprestimo>> findByLivroId(@PathVariable Long id) {
        return ResponseEntity.ok(emprestimoServices.findByLivroId(id));
    }
}
