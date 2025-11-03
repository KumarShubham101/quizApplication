package com.shubham.quizApp.controller;

import com.shubham.quizApp.model.Questions;
import com.shubham.quizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")

public class QuestionController {
    @Autowired
    QuestionService questionService;
    @GetMapping("allQuestions")
    public List<Questions> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("difficulty/{difficulty}")
    public List<Questions> getQuestionsByDifficultyLevel(@PathVariable String difficulty){
        return questionService.getQuestionsByDifficultyLevel(difficulty);
    }
    @PostMapping("add")
    public String addQuestions(@RequestBody Questions questions){
        return questionService.addQuestions(questions);
    }

    @DeleteMapping("delete/{id}")
    public String  deleteQuestions(@PathVariable Long id){
        return questionService.deleteQuestions(id);
    }



}
