package com.quizapp.quizservice.dao;


import org.springframework.data.jpa.repository.JpaRepository;

import com.quizapp.quizservice.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
