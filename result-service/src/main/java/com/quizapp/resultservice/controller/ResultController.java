package com.quizapp.resultservice.controller;

import com.quizapp.resultservice.model.Result;
import com.quizapp.resultservice.service.ResultService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/result")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService service;

    // ✅ Save Result (Student submits quiz)
    @PostMapping("/save")
    public ResponseEntity<Result> saveResult(@RequestBody Result result) {
        return ResponseEntity.ok(service.saveResult(result));
    }

    // ✅ Student View Only Their Results
    @GetMapping("/student/{username}")
    public ResponseEntity<List<Result>> studentResults(@PathVariable String username) {
        return ResponseEntity.ok(service.getStudentResults(username));
    }

    // ✅ Teacher View All Results
    @GetMapping("/all")
    public ResponseEntity<List<Result>> allResults() {
        return ResponseEntity.ok(service.getAllResults());
    }
}
