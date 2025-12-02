package com.devmarcus.wordservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "palavras")

public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String termo;

    public Word() {}

    public Word(String termo) {
        this.termo = termo;
    }

    public Long getId() {
        return id;
    }

    public String getTermo() {
        return termo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTermo(String termo) {
        this.termo = termo;
    }
}
