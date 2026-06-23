package com.example.question_service.entity;

public class Answer {

	private int id;
	private String userAnswer;
	
	
	public Answer(int id, String userAnswer) {
		super();
		this.id = id;
		this.userAnswer = userAnswer;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserAnswer() {
		return userAnswer;
	}
	public void setUserAnswer(String userAnswer) {
		this.userAnswer = userAnswer;
	}
	
	
}
