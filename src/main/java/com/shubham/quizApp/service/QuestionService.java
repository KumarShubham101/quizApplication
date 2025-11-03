package com.shubham.quizApp.service;

import com.shubham.quizApp.dao.QuestionDao;
import com.shubham.quizApp.model.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;
    public List<Questions> getAllQuestions() {
        return questionDao.findAll();
    }

    public List<Questions> getQuestionsByDifficultyLevel(String difficulty) {
        return questionDao.getQuestionsByDifficultyLevel(difficulty);
    }

    public String addQuestions( Questions questions) {
       questionDao.save(questions);
       return "success";
    }

    public String deleteQuestions(Long id) {
        if (questionDao.existsById(id))
        {
            questionDao.deleteById(id);
            return "item deleted";
        }else{
            return "Question with ID " + id + " not found!";
        }
    }
}
