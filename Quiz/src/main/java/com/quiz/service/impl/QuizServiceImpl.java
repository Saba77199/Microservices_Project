package com.quiz.service.impl;

import com.quiz.entity.Quiz;
import com.quiz.repository.QuizRepository;
import com.quiz.service.QuestionClient;
import com.quiz.service.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {

    private QuizRepository quizRepository;

    private QuestionClient questionClient;

    public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
        this.quizRepository = quizRepository;
        this.questionClient = questionClient;
    }

    @Override
    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public Quiz get(Long id) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(()-> new RuntimeException("Quiz Id Not Found !!"));
        quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getQuizId()));
        return quiz;
    }

    @Override
    public List<Quiz> getAll() {
         List<Quiz> quizzes = quizRepository.findAll();
        List<Quiz> newQuiz = quizzes.stream().map(quiz -> {
             quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getQuizId()));
             return quiz;
         }).collect(Collectors.toList());
        return newQuiz;
    }


    @Override
    public Quiz updateQuiz(Long id, Quiz quiz) {
        Quiz quiz1 = quizRepository.findById(id).orElseThrow(()-> new RuntimeException("Quiz Id Not Found !!"));
        quiz1.setTitle(quiz.getTitle());
        return quizRepository.save(quiz1);
    }
}
