package com.quiz.controller;

import com.quiz.entity.Quiz;
import com.quiz.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    //    create
    @PostMapping
    public Quiz createQuiz(@RequestBody Quiz quiz){
        return quizService.createQuiz(quiz);
    }

//    getOne
    @GetMapping("{id}")
    public Quiz getQuiz(@PathVariable Long id){
        return quizService.get(id);
    }

    @GetMapping
    public List<Quiz> getAllQuiz(){
        return quizService.getAll();
    }

    @PutMapping("{id}")
    public Quiz updateQuiz(@PathVariable Long id, @RequestBody Quiz quiz){
        return quizService.updateQuiz(id, quiz);
    }
}
