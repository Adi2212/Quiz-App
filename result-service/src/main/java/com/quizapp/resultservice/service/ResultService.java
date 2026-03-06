package com.quizapp.resultservice.service;

import com.quizapp.resultservice.model.Result;
import com.quizapp.resultservice.repository.ResultRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultService {

    private final ResultRepository repository;

    // ✅ Save Result
    public Result saveResult(Result result) {
        return repository.save(result);
    }

    // ✅ Student Results
    public List<Result> getStudentResults(String username) {
        return repository.findByStudentUsername(username);
    }

    // ✅ Teacher View All
    public List<Result> getAllResults() {
        return repository.findAll();
    }
}
