package com.shubham.quizApp.service;

import com.shubham.quizApp.dao.QuestionDao;
import com.shubham.quizApp.dao.QuizDao;
import com.shubham.quizApp.dto.AnswerDTO;
import com.shubham.quizApp.model.QuestionWrapper;
import com.shubham.quizApp.model.Questions;
import com.shubham.quizApp.model.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String difficulty, int numQ, String tittle) {
      List<Questions> questions = questionDao.findRandomQuestionsByDifficulty(difficulty, numQ);

        Quiz quiz = new Quiz();
        quiz.setTittle(tittle);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }


    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Questions> questionsFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser=new ArrayList<>();
        for(Questions q:questionsFromDB){
            QuestionWrapper qw= new QuestionWrapper(q.getId(),q.getQuestionText(),q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD());
            questionsForUser.add(qw);
        }

        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<?> getResult(Integer id, List<AnswerDTO> answers) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Questions> questionsFromDB = quiz.get().getQuestions();
        Integer correct=0;
        Map<Long,String> mp=new HashMap<>();
        for(int i=0;i<questionsFromDB.size();i++){
            mp.put(questionsFromDB.get(i).getId(),questionsFromDB.get(i).getCorrectOption());
        }


        for(int i=0;i<answers.size();i++){
            if(answers.get(i).getAns().equals(mp.get(answers.get(i).getId()))){
                correct++;
            }
        }
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("message", correct+" are right out of "+questionsFromDB.size());
        responseBody.put("status", "success");
        responseBody.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(responseBody,HttpStatus.OK);

    }
}
