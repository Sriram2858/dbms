// src/main/java/com/example/demo/repository/ResultRepository.java
package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
}
