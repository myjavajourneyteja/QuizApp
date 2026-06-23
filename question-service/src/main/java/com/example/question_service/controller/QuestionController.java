package com.example.question_service.controller;

import java.util.ArrayList;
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

import com.example.question_service.service.QuestionService;
import com.example.question_service.entity.Answer;
import com.example.question_service.entity.Question;
import com.example.question_service.entity.QuestionToBeDisplayed;

@RestController
@RequestMapping("question")
public class QuestionController {

	@Autowired
	QuestionService questionService;

	@GetMapping("allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		try {
			
			ResponseEntity<List<Question>> responseEntity = new ResponseEntity<List<Question>>(
					questionService.getAllQuestions(), HttpStatus.OK);
			
			return responseEntity;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	@GetMapping("category/{category}")
	public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
		try {
			return new ResponseEntity<List<Question>>(questionService.getQuestionsByCategory(category), HttpStatus.OK);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	@PostMapping("addQuestion")
	public ResponseEntity<String> addQuestion(@RequestBody Question question) {
//		System.out.println("/Controllerrrrrrrrrrrrrrrrrrrr..............");
		
		try {
			return new ResponseEntity<String>(questionService.addQuestion(question), HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return new ResponseEntity<>("", HttpStatus.BAD_REQUEST);
	}
	
	@GetMapping("getQuestionIdsList")
	public ResponseEntity<List<Integer>> getQuestionIdsListForQuiz(@RequestParam String category, @RequestParam Integer noOfQuestions)
	{
		return new ResponseEntity<List<Integer>>(questionService.getQuestionIdsListForQuiz(category, noOfQuestions), HttpStatus.OK);
	}
	
	@PostMapping("getQuestionsForIds")
	public ResponseEntity<List<QuestionToBeDisplayed>> getQuestionsForIds(@RequestBody List<Integer> questionIdsList)
	{
		return new ResponseEntity<List<QuestionToBeDisplayed>>(questionService.getQuestionsForId(questionIdsList), HttpStatus.OK );
	}
	
	@PostMapping("getScoreForAnswers")
	public ResponseEntity<Integer> getScroreForAnswers(@RequestBody List<Answer> AnswersList)
	{
		return new ResponseEntity<Integer>(questionService.getScoreForAnswers(AnswersList), HttpStatus.OK);
	}
	
}
