package com.spring.QuizApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.spring.QuizApp.Entity.Question;
import com.spring.QuizApp.Service.QuestionService;


@RestController
@RequestMapping("/question")
public class QuestionController {
		
		@Autowired
		QuestionService questionService;
	
		@GetMapping("/allQuestions")
		public ResponseEntity<List<Question>>  getAllQuestion() {
		    return questionService.getAllQuestion();
		  
		}

		
		@GetMapping("/category/{category}")
		public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category) {
			return questionService.getQuestionsByCategory(category);
		}
		
		@PostMapping("/add")
		public ResponseEntity<String> addQuestion(@RequestBody Question question) {
			return questionService.addQuestion(question);
			
		}



}
