package com.dee.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dee.demo.model.QuestionWrapper;
import com.dee.demo.model.Response;
import com.dee.demo.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {
	

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(
            @RequestParam String category,
            @RequestParam int numQ,
            @RequestParam String title) {
        return quizService.createQuiz(category, numQ, title);
    }
    
    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
        // Call the service to get the questions
        List<QuestionWrapper> questionsForUser = quizService.getQuizQuestions(id);

        // Return the response with the list of QuestionWrapper DTOs and HTTP status 200 (OK)
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }
   
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id,@RequestBody List<Response> response){
    	return quizService.calculateResult(id,response);
    }
   
}
