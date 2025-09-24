package com.spring.QuizApp.Dao;

import com.spring.QuizApp.Entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {


}
