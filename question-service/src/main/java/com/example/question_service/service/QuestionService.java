package com.example.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.question_service.dao.QuestionDao;
import com.example.question_service.entity.Answer;
import com.example.question_service.entity.Question;
import com.example.question_service.entity.QuestionToBeDisplayed;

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

	public List<Integer> getQuestionIdsListForQuiz(String category, Integer noOfQuestions) 
	{
		return questionDao.findRandomQuestionsByCategory(category, noOfQuestions);
	}
	
	public List<QuestionToBeDisplayed> getQuestionsForId(List<Integer> questionIdsList)
	{
		List<QuestionToBeDisplayed> questionsToBeDisplayedList = new ArrayList<QuestionToBeDisplayed>();
		
		Question ques= new Question();
		
		for(Integer quesId: questionIdsList)
		{
			ques = questionDao.findById(quesId).get();
			
			QuestionToBeDisplayed questionToBeDisplayed = new QuestionToBeDisplayed(ques.getId(), ques.getQuestionDescription(), 
															ques.getOptionA(),ques.getOptionB(),ques.getOptionC());
			questionsToBeDisplayedList.add(questionToBeDisplayed);		
		}
		
		return questionsToBeDisplayedList;
	}
	
	public Integer getScoreForAnswers(List<Answer> AnswersList)
	{
		int score = 0;
		Question q =new Question();
		
		for (Answer a: AnswersList)
		{
			q = questionDao.findById(a.getId()).get();
			
			if(a.getUserAnswer().equals(q.getAnswer()))
					{
						score++;
					}
		
		}
		
		return score;
	}
}
