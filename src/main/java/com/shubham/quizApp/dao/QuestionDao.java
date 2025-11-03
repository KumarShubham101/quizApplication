package com.shubham.quizApp.dao;

import com.shubham.quizApp.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questions, Long> {
       List<Questions> getQuestionsByDifficultyLevel(String difficulty);

       //@Query(value = "SELECT * FROM questions q WHERE q.difficulty= :difficulty ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
//       @Query(value = "SELECT * FROM questions WHERE difficulty = ?1 ORDER BY RAND() LIMIT ?2", nativeQuery = true)
//
//       List<Questions> findRandomQuestionsByDifficulty(String difficulty, int numQ);

       // boolean existsById(Long id);


       @Query(value = "SELECT * FROM questions WHERE difficulty_level = :difficulty ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
       List<Questions> findRandomQuestionsByDifficulty(@Param("difficulty") String difficulty,
                                                       @Param("numQ") int numQ);
}
