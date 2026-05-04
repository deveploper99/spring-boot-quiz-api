package com.example.Quies.repository;

import com.example.Quies.entity.Category;
import com.example.Quies.entity.DifficultyLevel;
import com.example.Quies.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question,Long> {
    List<Question> findByCategory(Category category);

    List<Question> findByCategoryAndDifficultyLevel(Category category,DifficultyLevel difficultyLevel);

    @Query(value = "SELECT * FROM questions q WHERE q.category_id = :categoryId ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(Long categoryId, int numQ);
}
