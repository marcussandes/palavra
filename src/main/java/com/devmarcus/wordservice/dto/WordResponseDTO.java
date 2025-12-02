package com.devmarcus.wordservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class WordResponseDTO {

    private Long id;
    private String termo;

    public WordResponseDTO(Long id, String termo) {
        this.id = id;
        this.termo = termo;
    }

    public Long getId() {
        return id;
    }

    public String getTermo() {
        return termo;
    }
}
