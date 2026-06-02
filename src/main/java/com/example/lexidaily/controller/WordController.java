package com.example.lexidaily.controller;

import com.example.lexidaily.model.Word;
import com.example.lexidaily.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/words")
public class WordController {

    @Autowired
    private WordRepository wordRepository;

    @GetMapping
    public List<Word> getAllWords() {
        return wordRepository.findAll();
    }

    @PostMapping
    public Word addCustomWord(@RequestBody Word word) {
        return wordRepository.save(word);
    }

    @DeleteMapping("/{id}")
    public String deleteWord(@PathVariable Long id) {
        wordRepository.deleteById(id);
        return "Word with ID " + id + " has been successfully deleted.";
    }
}