package com.example.lexidaily.repository;

import com.example.lexidaily.model.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {
    // Free CRUD methods are inherited automatically here
}