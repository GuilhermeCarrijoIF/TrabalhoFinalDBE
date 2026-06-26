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

import br.edu.ifgoiano.biblioteca.model.Livro;
import br.edu.ifgoiano.biblioteca.services.LivroServices;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroServices livroServices;

    @PostMapping
    public ResponseEntity<Livro> create(@RequestBody Livro livro) {
        Livro entity = livroServices.create(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> update(@PathVariable Long id, @RequestBody Livro livro) {
        livro.setId(id);
        Livro entity = livroServices.update(livro);
        return ResponseEntity.ok(entity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        livroServices.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> findById(@PathVariable Long id) {
        return ResponseEntity.ok(livroServices.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Livro>> findAll() {
        return ResponseEntity.ok(livroServices.findAll());
    }

    @GetMapping("/autor/{id}")
    public ResponseEntity<List<Livro>> findByAutorId(@PathVariable Long id) {
        return ResponseEntity.ok(livroServices.findByAutorId(id));
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<Livro>> findByCategoriaId(@PathVariable Long id) {
        return ResponseEntity.ok(livroServices.findByCategoriaId(id));
    }
}
