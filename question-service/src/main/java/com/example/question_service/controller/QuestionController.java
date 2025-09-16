package com.example.question_service.controller;

import com.example.question_service.model.Question;
import com.example.question_service.model.QuestionsWrapper;
import com.example.question_service.model.Response;
import com.example.question_service.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.getAllQuestions());
        }catch (Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestion(@PathVariable String category){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.getQuestionByCategory(category));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.addQuestion(question));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(
            @RequestParam String category, @RequestParam Integer numQuestions){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.getQuestionForQuiz(category,numQuestions));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionsWrapper>> getQuestionFromIds(@RequestBody List<Integer> ids){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.getQuestionFromIds(ids));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(questionService.getScore(responses));
        }catch(Exception ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }


}
