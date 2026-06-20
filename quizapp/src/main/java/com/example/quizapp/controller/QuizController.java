package com.example.quizapp.controller;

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

import com.example.quizapp.entity.Answer;
import com.example.quizapp.entity.QuestionToBeDisplayed;
import com.example.quizapp.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {
	
	@Autowired
	QuizService quizService;
	
	
	@PostMapping("create") //using postMapping instead of GetMapping, so that the url parameters in the query string are hidden
	public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int noOfQuestions, @RequestParam String title)
	{
		quizService.createQuiz(category, noOfQuestions, title);
		
		return new ResponseEntity<String>("success", HttpStatus.CREATED);
	}
	
	@GetMapping("getQuiz/{quizId}")
	public ResponseEntity<List<QuestionToBeDisplayed>> getQuizById(@PathVariable Integer quizId)
	{
		List<QuestionToBeDisplayed> questionToBeDisplayedList = quizService.getQuizById(quizId);
		return new ResponseEntity<>(questionToBeDisplayedList,HttpStatus.OK);
	}
	
	@PostMapping("submit/{quizId}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable Integer quizId, @RequestBody List<Answer> AnswerList)
	{
		Integer score = quizService.submitQuizAndGetScore(quizId, AnswerList);
		return new ResponseEntity<Integer>(score, HttpStatus.OK);
	}
}
