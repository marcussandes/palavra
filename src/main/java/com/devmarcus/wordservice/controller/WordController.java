package com.devmarcus.wordservice.controller;

import com.devmarcus.wordservice.dto.WordRequestDTO;
import com.devmarcus.wordservice.dto.WordResponseDTO;
import com.devmarcus.wordservice.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/palavras")
public class WordController {

    @Autowired
    private WordService service;

    @PostMapping
    public ResponseEntity<WordResponseDTO> criar(@RequestBody WordRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<WordResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WordResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WordResponseDTO> atualizar(@PathVariable Long id, @RequestBody WordRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/existe/{id}")
    public ResponseEntity<Void> existe(@PathVariable Long id) {
        boolean existe = service.existe(id);
        if (existe)
            return ResponseEntity.ok().build();

        return ResponseEntity.notFound().build();
    }

}
