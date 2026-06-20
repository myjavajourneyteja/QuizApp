package com.example.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quizapp.dao.QuestionDao;
import com.example.quizapp.entity.Question;

@Service
public class QuestionService {

	@Autowired
	QuestionDao questionDao;

	public List<Question> getAllQuestions() {
		
		return questionDao.findAll();
	}

	public List<Question> getQuestionsByCategory(String category) {
		
		return questionDao.findByCategory(category);
	}
	
	public String addQuestion(Question question)
	{
		System.out.println("/Serviceeeeee..............");
		questionDao.save(question);
		return "Success";
	}
}
