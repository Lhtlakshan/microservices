package com.example.quiz_service.service;

import com.example.quiz_service.feign.QuizInterface;
import com.example.quiz_service.model.QuestionsWrapper;
import com.example.quiz_service.model.Quiz;
import com.example.quiz_service.model.Response;
import com.example.quiz_service.respository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizInterface quizInterface;

    public String createQuiz(String category, int numQ, String title) {
        try{
            List<Integer> questions = quizInterface.getQuestionForQuiz(category, numQ).getBody();
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setNumQ(questions);
            quizRepository.save(quiz);
            return "Quiz successfully created";
        }catch (Exception ex){
            return ex.getMessage();
        }
    }

    public List<QuestionsWrapper> getQuizQuestions(Integer id) {

        Quiz quiz = quizRepository.findById(id).get();
        List<Integer> qIds = quiz.getNumQ();
        List<QuestionsWrapper> questionsWrappers = quizInterface.getQuestionFromIds(qIds).getBody();
        return questionsWrappers;
    }

    public Integer submitQuiz(Integer id, List<Response> responses) {
//        Quiz quiz = quizRepository.findById(id).get();
//        List<Question> questions = quiz.getQuestions();
//
        int right = 0;
//        int i = 0;
//        for (Question q: questions){
//            if(q.getRightAnswer().equals(responses.get(i))){
//                right++;
//            }
//            i++;
//        }

        return right;
    }
}
