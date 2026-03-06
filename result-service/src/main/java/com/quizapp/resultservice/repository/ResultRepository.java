package com.quizapp.resultservice.repository;

import com.quizapp.resultservice.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Integer> {

    List<Result> findByStudentUsername(String username);
}
