package com.example.Quies.repository;

import com.example.Quies.entity.DifficultyLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DefficultyRepository extends JpaRepository<DifficultyLevel,Long> {

    Optional<DifficultyLevel> findByLevelName(Long aLong);
}
