package com.example.quiz_service.controller;

import com.example.quiz_service.model.QuestionsWrapper;
import com.example.quiz_service.model.QuizDto;
import com.example.quiz_service.model.Response;
import com.example.quiz_service.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping("/create")
    private ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(quizService.createQuiz(
                    quizDto.getCategoryName(),quizDto.getNumQ(),quizDto.getTitle()
            ));
        }catch (Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

        @GetMapping("/questions/{id}")
    public ResponseEntity<List<QuestionsWrapper>> getQuizQuestions(@PathVariable Integer id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(quizService.getQuizQuestions(id));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(quizService.submitQuiz(id,responses));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }
}
