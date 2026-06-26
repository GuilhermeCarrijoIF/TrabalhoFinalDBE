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

import br.edu.ifgoiano.biblioteca.model.Membro;
import br.edu.ifgoiano.biblioteca.services.MembroServices;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroServices membroServices;

    @PostMapping
    public ResponseEntity<Membro> create(@RequestBody Membro membro) {
        Membro entity = membroServices.create(membro);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Membro> update(@PathVariable Long id, @RequestBody Membro membro) {
        membro.setId(id);
        Membro entity = membroServices.update(membro);
        return ResponseEntity.ok(entity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        membroServices.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membro> findById(@PathVariable Long id) {
        return ResponseEntity.ok(membroServices.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Membro>> findAll() {
        return ResponseEntity.ok(membroServices.findAll());
    }
}
