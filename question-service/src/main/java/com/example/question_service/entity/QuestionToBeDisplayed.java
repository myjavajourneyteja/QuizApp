package com.example.question_service.entity;

public class QuestionToBeDisplayed {

	private Integer id;
	private String questionDescription;
	private String optionA;
	private String optionB;
	private String optionC;
	
	public QuestionToBeDisplayed(Integer id, String questionDescription, String optionA, String optionB,
			String optionC) {
		super();
		this.id = id;
		this.questionDescription = questionDescription;
		this.optionA = optionA;
		this.optionB = optionB;
		this.optionC = optionC;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getQuestionDescription() {
		return questionDescription;
	}
	public void setQuestionDescription(String questionDescription) {
		this.questionDescription = questionDescription;
	}
	public String getOptionA() {
		return optionA;
	}
	public void setOptionA(String optionA) {
		this.optionA = optionA;
	}
	public String getOptionB() {
		return optionB;
	}
	public void setOptionB(String optionB) {
		this.optionB = optionB;
	}
	public String getOptionC() {
		return optionC;
	}
	public void setOptionC(String optionC) {
		this.optionC = optionC;
	}
	
}
