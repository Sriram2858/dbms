// src/main/java/com/example/demo/controller/QueryController.java
package com.example.demo.controller;

import com.example.demo.model.Query;
import com.example.demo.repository.QueryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/queries")
@CrossOrigin(origins = "http://localhost:5173")
public class QueryController {
    private final QueryRepository queryRepository;

    public QueryController(QueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @GetMapping
    public List<Query> getAllQueries() {
        return queryRepository.findAll();
    }

    @PostMapping
    public Query createQuery(@RequestBody Query query) {
        return queryRepository.save(query);
    }
}
