package com.example.question_service.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.question_service.entity.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer>{
	
	List<Question> findByCategory (String category );
	
	@Query(value ="SELECT id FROM QUESTION where category = :category order by RANDOM() LIMIT :noOfQuestions", nativeQuery = true)
	List<Integer> findRandomQuestionsByCategory(String category, int noOfQuestions);
}

