// src/main/java/com/example/demo/controller/ResultController.java
package com.example.demo.controller;

import com.example.demo.model.Result;
import com.example.demo.repository.ResultRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:5173")
public class ResultController {
    private final ResultRepository resultRepository;

    public ResultController(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    @GetMapping
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    @PostMapping
    public Result uploadResult(@RequestBody Result result) {
        return resultRepository.save(result);
    }
}
