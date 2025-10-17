package com.serratec.trabalho_individual.controller;

import com.serratec.trabalho_individual.domain.Livro;
import com.serratec.trabalho_individual.repository.LivroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @GetMapping
    public List<Livro> findAll() {
        return livroRepository.findAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<Livro> findById(@PathVariable Long id) {
        Optional<Livro> livro = livroRepository.findById(id);
        if (livro.isPresent()) {
            return ResponseEntity.ok(livro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livro save(@Valid @RequestBody Livro livro) {
        return livroRepository.save(livro);
    }

    @PutMapping("{id}")
    public ResponseEntity<Livro> update(@PathVariable Long id, @Valid @RequestBody Livro livro) {
        boolean existsById = livroRepository.existsById(id);
        if (existsById) {
            livro.setId(id);
            return ResponseEntity.ok(livroRepository.save(livro));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        livroRepository.deleteById(id);
    }
}

