// src/main/java/com/example/demo/repository/QueryRepository.java
package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Query;

public interface QueryRepository extends JpaRepository<Query, Long> {
}
