package com.quiz.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class Question {

    private Long questionId;
    private String question;
    private Long quizId;
}