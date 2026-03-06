package com.quizapp.quizservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.quizapp.quizservice.model.ResultDto;

@FeignClient("RESULT-SERVICE")
public interface ResultFeignClient {

    @PostMapping("/result/save")
    ResponseEntity<?> saveResult(@RequestBody ResultDto resultDto);
}
