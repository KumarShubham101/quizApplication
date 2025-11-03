package com.shubham.quizApp.controller;

import com.shubham.quizApp.dto.AnswerDTO;
import com.shubham.quizApp.model.QuestionWrapper;
import com.shubham.quizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;
    @PostMapping("create")
    public  ResponseEntity<String> createQuiz(@RequestParam  String difficulty, @RequestParam int numQ, @RequestParam String tittle ){
        return quizService.createQuiz(difficulty, numQ, tittle);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);

    }
    @PostMapping("result/{id}")
    public ResponseEntity<?> getResult(@PathVariable Integer id,@RequestBody List<AnswerDTO> answers){
       return quizService.getResult(id,answers);

    }

}
