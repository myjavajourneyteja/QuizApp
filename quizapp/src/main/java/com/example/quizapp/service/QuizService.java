package com.example.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quizapp.dao.QuestionDao;
import com.example.quizapp.dao.QuizDao;
import com.example.quizapp.entity.Answer;
import com.example.quizapp.entity.Question;
import com.example.quizapp.entity.QuestionToBeDisplayed;
import com.example.quizapp.entity.Quiz;

@Service
public class QuizService {
	
	@Autowired
	QuestionDao questionDao;
	
	@Autowired
	QuizDao quizDao;
	
	public String createQuiz(String category, int noOfQuestions, String title)
	{
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionsList(questionDao.findRandomQuestionsByCategory(category, noOfQuestions));
		
		quizDao.save(quiz);
		
		return "success";
	}
	
	public List<QuestionToBeDisplayed> getQuizById(int quizId)
	{	
		Optional<Quiz> quiz= quizDao.findById(quizId);
		
		List<Question> QuestionsForQuiz= quiz.get().getQuestionsList(); //Here we are using quiz.get() because its optional object, 
																		//we need to use get() method to retrieve the object
		
		List<QuestionToBeDisplayed> questionDisplayList = new ArrayList<QuestionToBeDisplayed>();
		
		for(Question ques: QuestionsForQuiz)
		{
			QuestionToBeDisplayed questionToBeDisplayed = new QuestionToBeDisplayed(ques.getId(), ques.getQuestionDescription(), 
															ques.getOptionA(),ques.getOptionB(),ques.getOptionC());
			questionDisplayList.add(questionToBeDisplayed);		
		}
		
		return questionDisplayList;
	}
	
	public Integer submitQuizAndGetScore(Integer quizId,List<Answer> AnswerList)
	{
		Optional<Quiz> quiz = quizDao.findById(quizId);
		
		List<Question> questionsList = quiz.get().getQuestionsList();
		
		int i = 0;
		int score = 0;
		
		for (Answer a: AnswerList)
		{
			if(a.getUserAnswer().equals(questionsList.get(i).getAnswer()))
					{
						score++;
					}
		
			i++;
		}
		
		return score;
	}
	
	
}
