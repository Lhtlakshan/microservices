package com.example.question_service.service;

import com.example.question_service.model.Question;
import com.example.question_service.model.QuestionsWrapper;
import com.example.question_service.model.Response;
import com.example.question_service.respository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public String addQuestion(Question question) {
        try{
            questionRepository.save(question);
            return "Question saved";
        }catch(Exception ex){
            return "Error : "+ ex.getMessage();
        }
    }

    public List<Question> getQuestionByCategory(String category) throws Exception {
        try{
            return questionRepository.findByCategoryIgnoreCase(category);
        }catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }

    public List<Integer> getQuestionForQuiz(String category, Integer numQuestions) {
        List<Integer> qIds = questionRepository.findRandomQuestionIdByCategory(category,numQuestions);
        return qIds;
    }

    public List<QuestionsWrapper> getQuestionFromIds(List<Integer> ids) {
        List<Question> qList = new ArrayList<>();
        List<QuestionsWrapper> questionsWrappers = new ArrayList<>();

        for(Integer id: ids){
            Question q = questionRepository.findById(id).get();
            qList.add(q);
        }

        for (Question q:qList){
            QuestionsWrapper questionsWrapper = new QuestionsWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );

            questionsWrappers.add(questionsWrapper);
        }

        return questionsWrappers;
    }

    public Integer getScore(List<Response> responses) {

        int right = 0;
        for (Response res: responses){
            Question question = questionRepository.findById(res.getId()).get();
            if(question.getRightAnswer().equals(res.getResponse())){
                right++;
            }
        }

        return right;
    }
}
