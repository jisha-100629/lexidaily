package com.example.lexidaily.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "words")
public class Word {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String word;
    private String definition;
    private LocalDate fetchedDate;

    // Default Constructor (Required by JPA)
    public Word() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getWord() { return word; }
    public void setWord(String word) { this.word = word; }
    public String getDefinition() { return definition; }
    public void setDefinition(String definition) { this.definition = definition; }
    public LocalDate getFetchedDate() { return fetchedDate; }
    public void setFetchedDate(LocalDate fetchedDate) { this.fetchedDate = fetchedDate; }
}