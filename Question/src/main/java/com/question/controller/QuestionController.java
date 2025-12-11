package com.question.controller;

import com.question.entity.Question;
import com.question.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public Question createQuestion(@RequestBody Question question) {
        return questionService.createQuestion(question);
    }

    @GetMapping("{id}")
    public Question getOne(@PathVariable Long id) {
        return questionService.findById(id);
    }

    @GetMapping
    public List<Question> getAll() {
        return questionService.getAllQuestion();
    }

    @PutMapping("{id}")
    public Question updateQuestion(@PathVariable Long id,@RequestBody Question question) {
        return questionService.updateQuestion(id, question);
    }

//    get question of specific quiz
    @GetMapping("/quiz/{quizId}")
    public List<Question> getQuestionsOfQuiz(@PathVariable Long quizId) {
        return questionService.getQuestionsOfQuiz(quizId);
    }
}
