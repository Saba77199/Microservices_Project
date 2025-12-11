package com.question.service;

import com.question.entity.Question;

import java.util.List;

public interface QuestionService {

//    create
    Question createQuestion(Question question);

//    get One
    Question findById(Long id);

//    getAll
    List<Question> getAllQuestion();

    Question updateQuestion(Long id, Question question);

    List<Question> getQuestionsOfQuiz(Long quizId);
}
