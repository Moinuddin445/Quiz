package com.engineer.Quizapp.service;

import com.engineer.Quizapp.dao.QuestionDao;
import com.engineer.Quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questiondao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questiondao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return new ResponseEntity<>(questiondao.findAll(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity<>(questiondao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return new ResponseEntity<>(questiondao.findByCategory(category), HttpStatus.BAD_REQUEST);
    }

    public String addQuestion(Question question) {
        questiondao.save(question);
        return "Question added successfully.";
    }

    public String updateQuestion(Integer id , Question updatedQuestion) {
        return questiondao.findById(id)
                .map(existing -> {
                    existing.setQuestionTitle(updatedQuestion.getQuestionTitle());
                    existing.setOption1(updatedQuestion.getOption1());
                    existing.setOption2(updatedQuestion.getOption2());
                    existing.setOption3(updatedQuestion.getOption3());
                    existing.setOption4(updatedQuestion.getOption4());
                    existing.setRightAnswer(updatedQuestion.getRightAnswer());
                    existing.setDifficultyLevel(updatedQuestion.getDifficultyLevel());
                    existing.setCategory(updatedQuestion.getCategory());
                    return "Successfully updated Question";
                })
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

    }
}
