package com.quiz.service;

import com.quiz.entity.Quiz;

import java.util.List;

public interface QuizService {

//    create
    Quiz createQuiz(Quiz quiz);
//    getOne
    Quiz get(Long id);

//    getAll
    List<Quiz> getAll();

    Quiz updateQuiz(Long id, Quiz quiz);
}
