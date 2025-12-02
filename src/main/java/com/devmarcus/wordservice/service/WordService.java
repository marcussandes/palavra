package com.devmarcus.wordservice.service;

import com.devmarcus.wordservice.dto.WordRequestDTO;
import com.devmarcus.wordservice.dto.WordResponseDTO;
import com.devmarcus.wordservice.entity.Word;
import com.devmarcus.wordservice.producer.WordEventProducer;
import com.devmarcus.wordservice.repository.WordRepository;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
@NoArgsConstructor
public class WordService {

    @Autowired
    private WordRepository repository;

    @Autowired
    public WordEventProducer eventProducer;

    public WordResponseDTO criar(WordRequestDTO dto) {
        Word word = new Word(dto.getTermo());
        Word salva = repository.save(word);
        return new WordResponseDTO(
                salva.getId(),
                salva.getTermo());
    }

    public List<WordResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(w -> new WordResponseDTO(w.getId(), w.getTermo()))
                .toList();
    }

    public WordResponseDTO buscarPorId(Long id) {
        Word w = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palavra não encontrada"));

        return new WordResponseDTO(w.getId(), w.getTermo());
    }

    public WordResponseDTO atualizar(Long id, WordRequestDTO dto) {
        Word w = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palavra não encontrada"));

        w.setTermo(dto.getTermo());
        Word atualizado = repository.save(w);

        return new WordResponseDTO(atualizado.getId(), atualizado.getTermo());
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Palavra não encontrada");
        }
        repository.deleteById(id);

        eventProducer.enviarPalavraExcluida(id);
    }

    public boolean existe(Long id) {
        return repository.existsById(id);
    }



}
