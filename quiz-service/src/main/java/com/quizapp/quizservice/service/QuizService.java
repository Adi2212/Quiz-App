package com.quizapp.quizservice.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizapp.quizservice.dao.QuizDao;
import com.quizapp.quizservice.feign.QuizInterface;
import com.quizapp.quizservice.feign.ResultFeignClient;
import com.quizapp.quizservice.model.QuestionWrapper;
import com.quizapp.quizservice.model.Quiz;
import com.quizapp.quizservice.model.Response;
import com.quizapp.quizservice.model.ResultDto;
import com.quizapp.quizservice.security.SecurityUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {

   
    private final QuizDao quizDao;
    private final QuizInterface quizInterface;
    private final ResultFeignClient resultFeignClient;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
          Quiz quiz = quizDao.findById(id).get();
          List<Integer> questionIds = quiz.getQuestionIds();
          ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
          return questions;

    }

 // ✅ Submit Quiz + Save Result Automatically
    public ResponseEntity<Integer> calculateResult(Long quizId,
                                                  List<Response> responses) {

        // Step 1: Get Score from Question Service
        Integer score = quizInterface.getScore(responses).getBody();

        // Step 2: Get Logged In Student Username
        String studentUsername = SecurityUtil.getLoggedInUsername();

        // Step 3: Build Result Object
        ResultDto resultDto = new ResultDto(
                quizId,
                studentUsername,
                score
        );

        // Step 4: Save Result into Result Service
        resultFeignClient.saveResult(resultDto);

        // Step 5: Return Score
        return ResponseEntity.ok(score);
    }
}
