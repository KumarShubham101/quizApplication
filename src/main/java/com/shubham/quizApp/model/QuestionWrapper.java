package com.shubham.quizApp.model;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class QuestionWrapper {
    private Long id;

   // @Column(name = "question_text")
    private String questionText;

  //  @Column(name = "option_a")
    private String optionA;

   // @Column(name = "option_b")
    private String optionB;

   // @Column(name = "option_c")
    private String optionC;
    private String optionD;
    public QuestionWrapper(Long id, String questionText, String optionA, String optionB, String optionC, String optionD) {
        this.id = id;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
    }

    //  @Column(name = "option_d")

}
